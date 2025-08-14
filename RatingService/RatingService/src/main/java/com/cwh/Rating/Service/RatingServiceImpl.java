package com.cwh.Rating.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cwh.Rating.Entity.Rating;
import com.cwh.Rating.Repository.RatingRepository;

@Service
public class RatingServiceImpl implements RatingService {

	@Autowired
	private RatingRepository ratingrepo;

	@Override
	public Rating create(Rating rating) {

		return ratingrepo.save(rating);
	}

	@Override
	public List<Rating> getAllRatings() {

		return ratingrepo.findAll();
	}

	@Override
	public List<Rating> getRatingByUserId(String userId) {

		return ratingrepo.findByUserId(userId);
	}

	@Override
	public List<Rating> getRatingByHotelId(String hotelId) {

		return ratingrepo.findByHotelId(hotelId);
	}

}
