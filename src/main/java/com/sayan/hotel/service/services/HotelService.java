package com.sayan.hotel.service.services;

import java.util.List;

import com.sayan.hotel.service.entities.Hotel;

public interface HotelService {

	public Hotel createHotel(Hotel hotel);

	public Hotel getHotel(String hid);

	public List<Hotel> getAllHotels();

}
