package com.plaatjie.transport.controller;

import com.plaatjie.transport.model.Booking;
import com.plaatjie.transport.service.BookingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping("/bookings")
    public Booking saveBooking(@RequestBody Booking booking) {

        if (booking.getStatus() == null) {
            booking.setStatus("Pending");
        }

        return service.saveBooking(booking);
    }

    @GetMapping("/bookings")
    public List<Booking> getBookings() {
        return service.getAllBookings();
    }

    @GetMapping("/bookings/search")
    public List<Booking> searchBookings(
            @RequestParam String name) {

        return service.searchBookings(name);
    }

    @DeleteMapping("/bookings/{id}")
    public void deleteBooking(
            @PathVariable Long id) {

        service.deleteBooking(id);
    }
}