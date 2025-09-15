package com.example.demo;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    public void testLogin_Success() {
        // Given
        User user = createTestUser("testuser", "password");
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));

        // When
        Optional<User> result = userService.login("testuser", "password");

        // Then
        assertTrue(result.isPresent());
        assertEquals("testuser", result.get().getUsername());
        verify(userRepository, times(1)).findByUsername("testuser");
    }

    @Test
    public void testLogin_WrongPassword() {
        // Given
        User user = createTestUser("testuser", "password");
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));

        // When
        Optional<User> result = userService.login("testuser", "wrongpassword");

        // Then
        assertFalse(result.isPresent());
        verify(userRepository, times(1)).findByUsername("testuser");
    }

    @Test
    public void testLogin_UserNotFound() {
        // Given
        when(userRepository.findByUsername("nonexistent")).thenReturn(Optional.empty());

        // When
        Optional<User> result = userService.login("nonexistent", "password");

        // Then
        assertFalse(result.isPresent());
        verify(userRepository, times(1)).findByUsername("nonexistent");
    }

    @Test
    public void testRegister() {
        // Given
        User userToSave = createTestUser("newuser", "password");
        User savedUser = createTestUser("newuser", "password");
        savedUser.setId(1L);

        when(userRepository.save(userToSave)).thenReturn(savedUser);

        // When
        User result = userService.register(userToSave);

        // Then
        assertEquals(1L, result.getId());
        assertEquals("newuser", result.getUsername());
        verify(userRepository, times(1)).save(userToSave);
    }

    private User createTestUser(String username, String password) {
        return new User(username, password);
    }
}