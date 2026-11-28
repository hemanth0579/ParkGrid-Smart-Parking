package com.parkgrid.booking.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.parkgrid.booking.entity.Booking;
import com.parkgrid.booking.service.BookingService;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // 1. Create Booking and Generate Acknowledgement
    @PostMapping
    public ResponseEntity<Map<String, Object>> createBooking(
            @RequestBody Booking booking) {

        Booking savedBooking = bookingService.createBooking(booking);

        Map<String, Object> response = new HashMap<>();

        response.put("message", "Parking Booking Successful!");
        response.put("bookingId", savedBooking.getId());
        response.put("bookingDetails", savedBooking);
        response.put("status", savedBooking.getStatus());

        response.put("acknowledgement",
                "Thank you for choosing ParkGrid Solutions. "
                + "Your parking slot has been successfully booked.");

        return ResponseEntity.ok(response);
    }

    // 2. Get All Bookings
    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {

        return ResponseEntity.ok(
                bookingService.getAllBookings());
    }

    // 3. Get Booking By ID
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(
            @PathVariable Long id) {

        return bookingService.getBookingById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 4. Get Bookings By User ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Booking>> getBookingsByUser(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                bookingService.getBookingsByUser(userId));
    }

    // 5. Get Bookings By Parking Slot ID
    @GetMapping("/slot/{slotId}")
    public ResponseEntity<List<Booking>> getBookingsBySlot(
            @PathVariable Long slotId) {

        return ResponseEntity.ok(
                bookingService.getBookingsBySlot(slotId));
    }

    // 6. Cancel Booking
    @PutMapping("/{id}/cancel")
    public ResponseEntity<Booking> cancelBooking(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                bookingService.cancelBooking(id));
    }
}