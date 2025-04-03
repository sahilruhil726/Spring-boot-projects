package com.propertyapp.property.service;

import com.propertyapp.property.entity.AgentProfile;
import com.propertyapp.property.rep.AgentProfileRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AgentProfileServiceTest {

    @Mock
    private AgentProfileRepository agentProfileRepository;

    @InjectMocks
    private AgentProfileService agentProfileService;

    private AgentProfile mockProfile;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Create mock agent profile
        mockProfile = new AgentProfile();
        mockProfile.setId("12345");
        mockProfile.setName("John Doe");

        // Create and set ContactInfo
        AgentProfile.ContactInfo contactInfo = new AgentProfile.ContactInfo();
        contactInfo.setPhone("9876543210");
        contactInfo.setEmail("john.doe@example.com");
        mockProfile.setContactInfo(contactInfo);

        mockProfile.setService("Real Estate");
    }

    @Test
    void testCreateProfile() {
        when(agentProfileRepository.save(mockProfile)).thenReturn(mockProfile);

        AgentProfile createdProfile = agentProfileService.createProfile(mockProfile);

        assertNotNull(createdProfile);
        assertEquals("John Doe", createdProfile.getName());
        assertEquals("9876543210", createdProfile.getContactInfo().getPhone());
        assertEquals("Real Estate", createdProfile.getService());

        verify(agentProfileRepository, times(1)).save(mockProfile);
    }

    @Test
    void testUpdateProfile_Success() {
        when(agentProfileRepository.findById("12345")).thenReturn(Optional.of(mockProfile));
        when(agentProfileRepository.save(any(AgentProfile.class))).thenReturn(mockProfile);

        // Create updated profile
        AgentProfile updatedProfile = new AgentProfile();
        updatedProfile.setName("Jane Doe");

        // Update ContactInfo
        AgentProfile.ContactInfo updatedContactInfo = new AgentProfile.ContactInfo();
        updatedContactInfo.setPhone("9998887776");
        updatedContactInfo.setEmail("jane.doe@example.com");
        updatedProfile.setContactInfo(updatedContactInfo);

        updatedProfile.setService("Property Consultant");

        AgentProfile result = agentProfileService.updateProfile("12345", updatedProfile);

        assertNotNull(result);
        assertEquals("Jane Doe", result.getName());
        assertEquals("9998887776", result.getContactInfo().getPhone());
        assertEquals("Property Consultant", result.getService());

        verify(agentProfileRepository, times(1)).findById("12345");
        verify(agentProfileRepository, times(1)).save(any(AgentProfile.class));
    }

    @Test
    void testUpdateProfile_NotFound() {
        when(agentProfileRepository.findById("99999")).thenReturn(Optional.empty());

        Exception exception = assertThrows(RuntimeException.class, () -> {
            agentProfileService.updateProfile("99999", new AgentProfile());
        });

        assertEquals("Agent Profile with ID 99999 not found.", exception.getMessage());

        verify(agentProfileRepository, times(1)).findById("99999");
        verify(agentProfileRepository, never()).save(any(AgentProfile.class));
    }
}
