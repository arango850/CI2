package com.games.back.mock.services;

import java.sql.Timestamp;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.ActiveProfiles;

import com.games.back.model.Role;
import com.games.back.model.User;
import com.games.back.repository.IUserRepository;
import com.games.back.services.impl.UserServiceImpl;

@ExtendWith(MockitoExtension.class)
@ActiveProfiles("test")
public class UserServiceTest {
    @Mock
    private IUserRepository userRepository;
    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void testMock(){
        
    }

    @Test
    void findByIdShouldRetrieverUserWhenExists(){
        Role role = new Role();
        role.setId(1L);
        role.setName("Admin");
        
        User newUser = new User();
        newUser.setId(10L);
		newUser.setUsername("user100");
		newUser.setPassword_hash("password123456");
		newUser.setCreatedAt(Timestamp.valueOf("2023-01-01 10:00:00"));
		newUser.setEmail("email@example.com");
		newUser.setRole(role);

        when(userRepository.findById(10L)).thenReturn(Optional.of(newUser));

        User userFound = userService.findById(10L);
        assertNotNull(userFound);
		assertTrue(userFound.getId().equals(newUser.getId()));
    }

    @Test
    void saveShouldPersistUser(){
        Role role = new Role();
        role.setId(1L);
        role.setName("User");

        User newUser = new User();
        newUser.setId(10L);
		newUser.setUsername("user100");
		newUser.setPassword_hash("password123456");
		newUser.setCreatedAt(Timestamp.valueOf("2023-01-01 10:00:00"));
		newUser.setEmail("email@example.com");
		newUser.setRole(role);

        when(userRepository.save(newUser)).thenReturn(newUser);

        User userSaved = userService.save(newUser);
        assertNotNull(userSaved);
        assertTrue(userSaved.getId().equals(newUser.getId()));
        assertTrue(userSaved.getUsername().equals(newUser.getUsername()));

    }
}
