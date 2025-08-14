package com.cwh.user.service.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.cwh.user.service.Entity.Hotel;
import com.cwh.user.service.Entity.Rating;
import com.cwh.user.service.Entity.User;
import com.cwh.user.service.Exception.ResourceNotFoundException;
import com.cwh.user.service.ExternalService.HotelService;
import com.cwh.user.service.Repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private RestTemplate restTemplate;
	
	@Autowired
	private HotelService hotelservice;

	private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

	@Override
	public User saveUser(User user) {
		String randomUserId = UUID.randomUUID().toString();
		user.setUserId(randomUserId);
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUser() {
		return userRepository.findAll();
	}

	@Override
	public User getUser(String userId) {
		
		 // Fetch user from database
	    User user = userRepository.findById(userId)
	            .orElseThrow(() -> new ResourceNotFoundException("User with given id is not found !! " + userId));

	    // Fetch Ratings from Rating Service (Using ParameterizedTypeReference)
	    ResponseEntity<List<Rating>> ratingResponse = restTemplate.exchange(
	            "http://RATINGSERVICE/ratings/users/" + user.getUserId(),
	            HttpMethod.GET,
	            null,
	            new ParameterizedTypeReference<List<Rating>>() {}
	    );

	    List<Rating> ratingOfUser = ratingResponse.getBody();

	    logger.info("Ratings fetched: {}", ratingOfUser);

	    // Use Feign Client instead of RestTemplate for hotel calls
        List<Rating> ratingList = ratingOfUser.stream().map(rating -> {
            Hotel hotel = hotelservice.getHotel(rating.getHotelId()); // Feign client call
            rating.setHotel(hotel);
            return rating;
        }).collect(Collectors.toList());
	    user.setRatings(ratingList);

	    return user;
	}

}
