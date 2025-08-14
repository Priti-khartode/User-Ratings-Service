package com.cwh.Rating.Repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.cwh.Rating.Entity.Rating;

public interface RatingRepository extends MongoRepository<Rating ,String> {

	// custom creating method
	List<Rating> findByUserId(String userId);
	List<Rating> findByHotelId(String hotelId);
	
	
}
