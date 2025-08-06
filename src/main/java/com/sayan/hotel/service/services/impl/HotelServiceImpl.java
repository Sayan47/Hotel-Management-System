package com.sayan.hotel.service.services.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sayan.hotel.service.entities.Hotel;
import com.sayan.hotel.service.repos.HotelRepository;
import com.sayan.hotel.service.services.HotelService;

@Service
public class HotelServiceImpl implements HotelService {

	@Autowired
	private HotelRepository hotelRepository;

	@Override
	public Hotel createHotel(Hotel hotel) {
		hotel.setId(UUID.randomUUID().toString());
		Hotel savedHotel = hotelRepository.save(hotel);
		return savedHotel;
	}

	@Override
	public Hotel getHotel(String hid) {
		return hotelRepository.findById(hid).orElseThrow();
	}

	@Override
	public List<Hotel> getAllHotels() {
		return hotelRepository.findAll();
	}

}
