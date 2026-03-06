package com.example.reservation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.reservation.model.TransportType;
import com.example.reservation.model.Trip;
import com.example.reservation.service.TripService;

@RestController
@RequestMapping("/trips")
public class TripController {
	
	
		@Autowired
		private TripService service;
		
		@GetMapping
		public List<Trip> getAll(){
			return service.getAllTrips();
		}
		
		@PostMapping
		public Trip create(@RequestBody Trip trip) {
			return service.addTrip(trip);
		}
		
		@PutMapping("/{id}/book/{seats}")
		public Trip book(@PathVariable Long id, @PathVariable int seats) {
			return service.bookSeats(id, seats);
		}
		
		@GetMapping("/search")
		public List<Trip> searchTrips(
			@RequestParam String source,
			@RequestParam String destination,
			@RequestParam TransportType type,
			@RequestParam int seats){
			return service.searchTrips(source, destination, type, seats);
		}
		@GetMapping("/maxSeats")
		public Trip mostAvailable() {
			return service.maxAvailable();
		}
		
		@GetMapping("/")
		public String home() {
		    return "index";
		}

		
		
	}


