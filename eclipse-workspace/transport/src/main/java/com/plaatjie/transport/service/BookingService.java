package com.plaatjie.transport.service;

import com.plaatjie.transport.model.Booking;
import com.plaatjie.transport.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository repository;

    public BookingService(BookingRepository repository) {
        this.repository = repository;
    }

    public Booking saveBooking(Booking booking) {
        return repository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return repository.findAll();
    }

    public List<Booking> searchBookings(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    public Booking getBooking(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteBooking(Long id) {
        repository.deleteById(id);
    }

    public long totalBookings() {
        return repository.count();
    }

    public double totalRevenue() {
        return repository.findAll()
                .stream()
                .mapToDouble(b -> b.getFare() == null ? 0 : b.getFare())
                .sum();
    }
}