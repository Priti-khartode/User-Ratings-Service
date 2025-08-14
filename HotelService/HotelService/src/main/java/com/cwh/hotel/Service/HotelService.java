package com.cwh.hotel.Service;

import java.util.List;

import com.cwh.hotel.Entity.Hotel;

public interface HotelService {

	//create Hotels
	Hotel create(Hotel hotel);
	
	// get all Hotels
	List<Hotel> getAll();
	
	// single hotel
	Hotel get(String id);
	
	
	
}
