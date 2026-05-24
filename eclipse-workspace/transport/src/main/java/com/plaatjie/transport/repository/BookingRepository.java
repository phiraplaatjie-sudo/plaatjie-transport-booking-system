package com.plaatjie.transport.repository;

import com.plaatjie.transport.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository
        extends JpaRepository<Booking, Long> {

    List<Booking> findByNameContainingIgnoreCase(String name);

}