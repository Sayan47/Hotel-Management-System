package com.sayan.hotel.service.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sayan.hotel.service.entities.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, String> {

}
