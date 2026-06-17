package com.example.demoproject1loginpage;

import com.example.demoproject1loginpage.domain.User;
import com.example.demoproject1loginpage.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserControllerTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserController userController;

    @BeforeEach
    void setup() {
        userController = new UserController();
        userController.userRepository = userRepository;
    }

    @Test
    void testRegisterExistingUser() {
        User user = new User("username", "password");
        when(userRepository.findByUsername(user.getUsername())).thenReturn(user);
        ResponseEntity<User> response = userController.register(user);
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
    }

    @Test
    void testRegisterNewUser() {
        User user = new User("username", "password");
        when(userRepository.findByUsername(user.getUsername())).thenReturn(null);
        when(userRepository.save(any(User.class))).thenReturn(user);
        ResponseEntity<User> response = userController.register(user);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(user, response.getBody());
    }

    @Test
    void testLoginExistingUser() {
        User user = new User("username", "password");
        User existingUser = new User("username", "password");
        when(userRepository.findByUsername(user.getUsername())).thenReturn(existingUser);
        ResponseEntity<User> response = userController.login(user);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(existingUser, response.getBody());
    }

    @Test
    void testLoginNonExistingUser() {
        User user = new User("username", "password");
        when(userRepository.findByUsername(user.getUsername())).thenReturn(null);
        ResponseEntity<User> response = userController.login(user);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    void testLoginIncorrectPassword() {
        User user = new User("username", "password");
        User existingUser = new User("username", "wrongPassword");
        when(userRepository.findByUsername(user.getUsername())).thenReturn(existingUser);
        ResponseEntity<User> response = userController.login(user);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    void testDeleteExistingUser() {
        User user = new User("username", "password");
        User existingUser = new User("username", "password");
        when(userRepository.findByUsername(user.getUsername())).thenReturn(existingUser);
        ResponseEntity<Void> response = userController.deleteUser(user);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        userRepository.delete(existingUser);
    }

    @Test
    void testDeleteNonExistingUser() {
        User user = new User("username", "password");
        when(userRepository.findByUsername(user.getUsername())).thenReturn(null);
        ResponseEntity<Void> response = userController.deleteUser(user);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}