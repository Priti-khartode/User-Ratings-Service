package com.cwh.Rating.Service;

import java.util.List;

import com.cwh.Rating.Entity.Rating;

public interface RatingService {

	// create

	Rating create(Rating rating);

	// get all ratings
	List<Rating> getAllRatings();

	// get all by userId
	List<Rating> getRatingByUserId(String userId);

	// get all by hotel
     List<Rating> getRatingByHotelId(String hotelId); 
}
