package com.example.reservation.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.reservation.model.TransportType;
import com.example.reservation.model.Trip;
import com.example.reservation.repository.TripRepository;

@Service
public class TripService {

	@Autowired
	private TripRepository repo;
	
	public List<Trip> getAllTrips(){
		return repo.findAll();
		
	}
	public Trip addTrip (Trip trip) {
		return repo.save(trip);
	}
	
	public Trip updateTrip(Long id, Trip trip) {
		Trip existing = repo.findById(id).orElseThrow(()-> new RuntimeException("Not Found"));
		existing.setSource(trip.getSource());
		existing.setDestination(trip.getDestination());
		existing.setDate(trip.getDate());
		existing.setTotalSeats(trip.getTotalSeats());
		existing.setAvailableSeats(trip.getAvailableSeats());
		existing.setTransportType(trip.getTransportType());
		
		return repo.save(existing);
				
	}
	public Trip bookSeats(Long id, int seats) {
		Trip trip = repo.findById(id).orElseThrow(()-> new RuntimeException("Not Found"));
		if(trip.getAvailableSeats()< seats) {
			throw new RuntimeException("Not enough seats");
		}
		trip.setAvailableSeats(trip.getAvailableSeats() - seats);
		return repo.save(trip);
	}
	
	public List<Trip> searchTrips(String src, String des, TransportType t, int seats){
		return repo.findBySourceAndDestinationAndTransportTypeAndAvailableSeatsGreaterThan(src, des, t, seats);
	}
	
	public Trip maxAvailable() {
		return repo.findMaxAvailable().get(0);
	}
	
}


























