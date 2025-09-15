package com.games.back;

import java.sql.Timestamp;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.games.back.model.Role;
import com.games.back.model.User;
import com.games.back.repository.IRoleRepository;
import com.games.back.services.IUserService;

@SpringBootTest
@ActiveProfiles("test")
class BackApplicationTests {

	@Autowired
	private IUserService userService;

	@Autowired
	private IRoleRepository roleRepository;

	@Test
	void contextLoads() {
	}

	@BeforeEach
	void cleanUp(){
		System.out.println("Cleaning up before test...");
	}

	@Test
	void findAllShouldRetrieveAllUsers(){
		List<User> users = userService.findAll();

		assertNotNull(users);
		assertTrue(users.size() > 0);

		
	}

	@Test
	void findByIdShouldRetrieverUser(){
		Role role = roleRepository.findById(1L).orElse(null);

		User newUser = new User();
		newUser.setUsername("user100");
		newUser.setPassword_hash("password123456");
		newUser.setCreatedAt(Timestamp.valueOf("2023-01-01 10:00:00"));
		newUser.setEmail("email@example.com");
		newUser.setRole(role);

		User userSaved =userService.save(newUser);


		User userFound = userService.findById(userSaved.getId());

		assertNotNull(userFound);
		assertTrue(userFound.getId().equals(userSaved.getId()));
	}

	@AfterAll
	static void cleanCollections() {
		System.out.println("Cleaning up after all tests...");
	}

}
