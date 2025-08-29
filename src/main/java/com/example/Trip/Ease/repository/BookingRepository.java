package com.example.Trip.Ease.repository;

import com.example.Trip.Ease.model.Booking;
import com.example.Trip.Ease.model.Cab;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Integer> {


}
