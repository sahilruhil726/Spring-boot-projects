package com.propertyapp.property.service;

import com.propertyapp.property.entity.VendorService;
import com.propertyapp.property.rep.ServiceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ServiceManagerTest {

    @Mock
    private ServiceRepository serviceRepository;

    @InjectMocks
    private ServiceManager serviceManager;

    private VendorService mockService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Create mock VendorService
        mockService = new VendorService();
        mockService.setId("123");
        mockService.setServiceName("Plumbing");
        mockService.setDescription("Basic plumbing services");
        mockService.setPricing(500.0); // Change: Set Double instead of String
        mockService.setAgentId("Agent001");
    }

    @Test
    void testAddService() {
        when(serviceRepository.save(mockService)).thenReturn(mockService);

        VendorService createdService = serviceManager.addService(mockService);

        assertNotNull(createdService);
        assertEquals("Plumbing", createdService.getServiceName());
        assertEquals(500.0, createdService.getPricing());

        verify(serviceRepository, times(1)).save(mockService);
    }

    @Test
    void testEditService_Success() {
        when(serviceRepository.findById("123")).thenReturn(Optional.of(mockService));
        when(serviceRepository.save(any(VendorService.class))).thenReturn(mockService);

        VendorService updatedService = new VendorService();
        updatedService.setServiceName("Electrical Work");
        updatedService.setDescription("Basic electrical repairs");
        updatedService.setPricing(700.0); // Change: Use Double instead of String

        VendorService result = serviceManager.editService("123", updatedService);

        assertNotNull(result);
        assertEquals("Electrical Work", result.getServiceName());
        assertEquals(700.0, result.getPricing());

        verify(serviceRepository, times(1)).findById("123");
        verify(serviceRepository, times(1)).save(any(VendorService.class));
    }

    @Test
    void testEditService_NotFound() {
        when(serviceRepository.findById("999")).thenReturn(Optional.empty());

        Exception exception = assertThrows(RuntimeException.class, () -> {
            serviceManager.editService("999", new VendorService());
        });

        assertEquals("Service with ID 999 not found.", exception.getMessage());

        verify(serviceRepository, times(1)).findById("999");
        verify(serviceRepository, never()).save(any(VendorService.class));
    }

    @Test
    void testGetServicesByAgentId() {
        List<VendorService> mockServiceList = Arrays.asList(mockService);
        when(serviceRepository.findByAgentId("Agent001")).thenReturn(mockServiceList);

        List<VendorService> services = serviceManager.getServicesByAgentId("Agent001");

        assertFalse(services.isEmpty());
        assertEquals(1, services.size());
        assertEquals("Plumbing", services.get(0).getServiceName());

        verify(serviceRepository, times(1)).findByAgentId("Agent001");
    }
}
