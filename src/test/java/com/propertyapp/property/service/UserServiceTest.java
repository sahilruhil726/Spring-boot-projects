package com.propertyapp.property.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.propertyapp.property.entity.User;
import com.propertyapp.property.exception.UserNotFoundException;
import com.propertyapp.property.rep.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User existingUser;
    private User updatedUser;

    @BeforeEach
    void setUp() {
        existingUser = new User();
        existingUser.setId("123");
        existingUser.setName("John Doe");
        existingUser.setEmail("john.doe@example.com");
        existingUser.setRole("USER");

        updatedUser = new User();
        updatedUser.setName("Jane Doe");
        updatedUser.setEmail("jane.doe@example.com");
        updatedUser.setRole("ADMIN");
    }

    @Test
    void testSaveOrUpdateUserProfile_Success() {
        when(userRepository.findById("123")).thenReturn(Optional.of(existingUser));
        when(userRepository.save(any(User.class))).thenReturn(updatedUser);

        User result = userService.saveOrUpdateUserProfile("123", updatedUser);

        assertNotNull(result);
        assertEquals("Jane Doe", result.getName());
        assertEquals("jane.doe@example.com", result.getEmail());
        assertEquals("ADMIN", result.getRole());

        verify(userRepository, times(1)).findById("123");
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testSaveOrUpdateUserProfile_UserNotFound() {
        when(userRepository.findById("999")).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, 
            () -> userService.saveOrUpdateUserProfile("999", updatedUser),
            "Expected UserNotFoundException when user is not found"
        );

        verify(userRepository, times(1)).findById("999");
        verify(userRepository, never()).save(any(User.class));
    }
}

