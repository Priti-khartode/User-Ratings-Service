package com.cwh.user.service.Controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cwh.user.service.Entity.User;
import com.cwh.user.service.Service.UserService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService userservice;

	private Logger logger = LoggerFactory.getLogger(UserController.class);

	@PostMapping
	// create user
	public ResponseEntity<User> CreateUser(@RequestBody User user) {
		User user1 = userservice.saveUser(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(user1);

	}

	@GetMapping("/{userId}")
	@CircuitBreaker(name = "ratingHotelBreaker", fallbackMethod = "ratingHotelFallback")
	public ResponseEntity<User> getSingleUser(@PathVariable String userId) {
		User user = userservice.getUser(userId);
		return ResponseEntity.ok(user);
	}

	// creating fall back method for circuitBreaker
	public ResponseEntity<User> ratingHotelFallback(String userId, Exception ex) {
		logger.info("fallback is executed beacuaseserver is down : ", ex.getMessage());

		User user = User.builder().
				email("dummy@gmail.com").
				name("Dummy")
				.about("This user is created dummy because some service is down").userId("141234").build();
               return new ResponseEntity<>(user,HttpStatus.OK);
	}

	@GetMapping
	public ResponseEntity<List<User>> getAllUser() {
		List<User> allusers = userservice.getAllUser();
		return ResponseEntity.ok(allusers);
	}
}