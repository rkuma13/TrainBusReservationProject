package com.example.reservation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.reservation.model.*;

public interface TripRepository extends JpaRepository<Trip, Long> {

	List<Trip> findBySourceAndDestinationAndTransportTypeAndAvailableSeatsGreaterThan(
			
			String source, String destination, TransportType type, int seats
			);
	
	@Query("SELECT t FROM Trip t ORDER By t.availableSeats DESC")
	List<Trip> findMaxAvailable();
}
