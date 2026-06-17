package com.example.demoproject1loginpage;

import com.example.demoproject1loginpage.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserTest {

    @Mock
    private User user;

    @BeforeEach
    void setup() {
        user = new User();
    }

    @Test
    void testGetId() {
        // Arrange
        user.setId(1L);

        // Act
        Long id = user.getId();

        // Assert
        assertThat(id).isEqualTo(1L);
    }

    @Test
    void testGetIdNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, user::getId);
    }

    @Test
    void testGetUsername() {
        // Arrange
        user.setUsername("test");

        // Act
        String username = user.getUsername();

        // Assert
        assertThat(username).isEqualTo("test");
    }

    @Test
    void testGetUsernameNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, user::getUsername);
    }

    @Test
    void testGetPassword() {
        // Arrange
        user.setPassword("test");

        // Act
        String password = user.getPassword();

        // Assert
        assertThat(password).isEqualTo("test");
    }

    @Test
    void testGetPasswordNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, user::getPassword);
    }

    @Test
    void testSetId() {
        // Act
        user.setId(1L);

        // Assert
        assertThat(user.getId()).isEqualTo(1L);
    }

    @Test
    void testSetUsername() {
        // Act
        user.setUsername("test");

        // Assert
        assertThat(user.getUsername()).isEqualTo("test");
    }

    @Test
    void testSetPassword() {
        // Act
        user.setPassword("test");

        // Assert
        assertThat(user.getPassword()).isEqualTo("test");
    }
}