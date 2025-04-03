package com.propertyapp.property.service;

import com.propertyapp.property.entity.Vendor;
import com.propertyapp.property.rep.VendorRepository;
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

class VendorServicTest {

    @Mock
    private VendorRepository vendorRepository;

    @InjectMocks
    private VendorServic vendorServic;

    private Vendor mockVendor;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Creating a mock Vendor
        mockVendor = new Vendor();
        mockVendor.setId("V123");
        mockVendor.setName("John Doe");
        mockVendor.setContactInfo("9876543210");
        mockVendor.setServices(Arrays.asList("Plumbing", "Electrical"));
        mockVendor.setRatings(4.5);
        mockVendor.setAvailability("Available");
    }

    @Test
    void testAddVendor() {
        when(vendorRepository.save(mockVendor)).thenReturn(mockVendor);

        Vendor createdVendor = vendorServic.addVendor(mockVendor);

        assertNotNull(createdVendor);
        assertEquals("John Doe", createdVendor.getName());
        assertEquals(4.5, createdVendor.getRatings());

        verify(vendorRepository, times(1)).save(mockVendor);
    }

    @Test
    void testUpdateVendor_Success() {
        when(vendorRepository.findById("V123")).thenReturn(Optional.of(mockVendor));
        when(vendorRepository.save(any(Vendor.class))).thenReturn(mockVendor);

        Vendor updatedVendor = new Vendor();
        updatedVendor.setName("Jane Doe");
        updatedVendor.setContactInfo("9998887776");
        updatedVendor.setServices(Arrays.asList("Carpentry"));
        updatedVendor.setRatings(5.0);
        updatedVendor.setAvailability("Busy");

        Vendor result = vendorServic.updateVendor("V123", updatedVendor);

        assertNotNull(result);
        assertEquals("Jane Doe", result.getName());
        assertEquals("9998887776", result.getContactInfo());
        assertEquals(5.0, result.getRatings());

        verify(vendorRepository, times(1)).findById("V123");
        verify(vendorRepository, times(1)).save(any(Vendor.class));
    }

    @Test
    void testUpdateVendor_NotFound() {
        when(vendorRepository.findById("999")).thenReturn(Optional.empty());

        Vendor result = vendorServic.updateVendor("999", new Vendor());

        assertNull(result);
        verify(vendorRepository, times(1)).findById("999");
        verify(vendorRepository, never()).save(any(Vendor.class));
    }

    @Test
    void testDeleteVendor() {
        doNothing().when(vendorRepository).deleteById("V123");

        vendorServic.deleteVendor("V123");

        verify(vendorRepository, times(1)).deleteById("V123");
    }

    @Test
    void testGetVendorsByAvailability() {
        List<Vendor> mockVendors = Arrays.asList(mockVendor);
        when(vendorRepository.findByAvailability("Available")).thenReturn(mockVendors);

        List<Vendor> vendors = vendorServic.getVendorsByAvailability("Available");

        assertFalse(vendors.isEmpty());
        assertEquals(1, vendors.size());
        assertEquals("John Doe", vendors.get(0).getName());

        verify(vendorRepository, times(1)).findByAvailability("Available");
    }

    @Test
    void testGetVendorsByService() {
        List<Vendor> mockVendors = Arrays.asList(mockVendor);
        when(vendorRepository.findByServicesContaining("Plumbing")).thenReturn(mockVendors);

        List<Vendor> vendors = vendorServic.getVendorsByService("Plumbing");

        assertFalse(vendors.isEmpty());
        assertEquals(1, vendors.size());
        assertEquals("John Doe", vendors.get(0).getName());

        verify(vendorRepository, times(1)).findByServicesContaining("Plumbing");
    }

    @Test
    void testGetAllVendors() {
        List<Vendor> mockVendors = Arrays.asList(mockVendor);
        when(vendorRepository.findAll()).thenReturn(mockVendors);

        List<Vendor> vendors = vendorServic.getAllVendors();

        assertFalse(vendors.isEmpty());
        assertEquals(1, vendors.size());
        assertEquals("John Doe", vendors.get(0).getName());

        verify(vendorRepository, times(1)).findAll();
    }
}

