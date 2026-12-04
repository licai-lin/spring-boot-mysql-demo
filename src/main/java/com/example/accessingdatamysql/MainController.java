package com.example.accessingdatamysql;

import java.net.URI;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

// REST controller for user CRUD operations
@RestController
@RequestMapping("/api/v1/users")
public class MainController {
	private final UserRepository userRepository;

	public MainController(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@GetMapping("/")
	public Iterable<User> getAllUsers() {
		return userRepository.findAll();
	}

	@PostMapping("/")
	public ResponseEntity<User> createUser(@RequestBody UserRequest request) {
		validateUserRequest(request);
		User user = new User();
		user.setName(request.name());
		user.setEmail(request.email());

		// Save the user and return its URI in the Location header
		User savedUser = userRepository.save(user);

		// Build the URI for the newly created user
		// HTTP/1.1 201 Created
		// Location: http://localhost:8080/api/v1/users/42
		URI location = ServletUriComponentsBuilder.fromCurrentRequestUri()
				.pathSegment("{id}").buildAndExpand(savedUser.getId()).toUri();

		// Return 201 Created with the saved user in the response body
		return ResponseEntity.created(location).body(savedUser);
	}

	@GetMapping("/{id}")
	public ResponseEntity<User> getUser(@PathVariable Integer id) {
		return ResponseEntity.of(userRepository.findById(id));
	}

	@PutMapping("/{id}")
	@Transactional
	public ResponseEntity<User> updateUser(@PathVariable Integer id, @RequestBody UserRequest request) {
		validateUserRequest(request);
		User user = findUser(id);
		user.setName(request.name());
		user.setEmail(request.email());
		return ResponseEntity.ok(user);
	}

	@DeleteMapping("/{id}")
	@Transactional
	public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
		userRepository.delete(findUser(id));
		return ResponseEntity.noContent().build();
	}

	private User findUser(Integer id) {
		return userRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
	}

	private static void validateUserRequest(UserRequest request) {
		if (isInvalidField(request.name()) || isInvalidField(request.email())) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Name and email must be nonblank and at most 255 characters long.");
		}
	}

	private static boolean isInvalidField(String value) {
		return value == null || value.isBlank() || value.codePointCount(0, value.length()) > 255;
	}
}
