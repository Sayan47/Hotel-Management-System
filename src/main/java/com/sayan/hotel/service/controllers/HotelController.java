package com.sayan.hotel.service.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sayan.hotel.service.entities.Hotel;
import com.sayan.hotel.service.services.HotelService;

@RestController
@RequestMapping("/hotels")
public class HotelController {

	@Autowired
	private HotelService hotelService;

	@PostMapping
	public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel) {
		Hotel createdHotel = hotelService.createHotel(hotel);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdHotel);

	}

	@GetMapping("/{hid}")
	public ResponseEntity<Hotel> getHotel(@PathVariable String hid) {

		return ResponseEntity.ok(hotelService.getHotel(hid));

	}

	@GetMapping
	public ResponseEntity<List<Hotel>> getAllHotel() {

		return ResponseEntity.ok(hotelService.getAllHotels());

	}

}
