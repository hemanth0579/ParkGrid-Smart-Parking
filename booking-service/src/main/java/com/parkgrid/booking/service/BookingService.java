package com.parkgrid.booking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.parkgrid.booking.entity.Booking;
import com.parkgrid.booking.repository.BookingRepository;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    // Create a new booking
    @Transactional
    public Booking createBooking(Booking booking) {

        // Check start and end time
        if (booking.getStartTime() == null ||
                booking.getEndTime() == null) {

            throw new RuntimeException(
                    "Start time and end time are required");
        }

        // Check whether end time is after start time
        if (!booking.getEndTime().isAfter(booking.getStartTime())) {

            throw new RuntimeException(
                    "End time must be after start time");
        }

        // Check for double booking
        List<Booking> overlappingBookings =
                bookingRepository.findOverlappingBookings(
                        booking.getParkingSlotId(),
                        booking.getStartTime(),
                        booking.getEndTime());

        if (!overlappingBookings.isEmpty()) {

            throw new RuntimeException(
                    "Parking slot is already booked for this time");
        }

        // Set default status
        if (booking.getStatus() == null ||
                booking.getStatus().isBlank()) {

            booking.setStatus("CONFIRMED");
        }

        return bookingRepository.save(booking);
    }

    // Get all bookings
    public List<Booking> getAllBookings() {

        return bookingRepository.findAll();
    }

    // Get booking by ID
    public Optional<Booking> getBookingById(Long id) {

        return bookingRepository.findById(id);
    }

    // Get bookings by user
    public List<Booking> getBookingsByUser(Long userId) {

        return bookingRepository.findByUserId(userId);
    }

    // Get bookings by parking slot
    public List<Booking> getBookingsBySlot(Long slotId) {

        return bookingRepository.findByParkingSlotId(slotId);
    }

    // Cancel booking
    @Transactional
    public Booking cancelBooking(Long id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found"));

        booking.setStatus("CANCELLED");

        return bookingRepository.save(booking);
    }
}