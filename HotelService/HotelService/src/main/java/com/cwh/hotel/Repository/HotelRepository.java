package com.cwh.hotel.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cwh.hotel.Entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel,String>{

}
