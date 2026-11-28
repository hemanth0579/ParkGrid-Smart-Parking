package com.parkgrid.parking.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.parkgrid.parking.entity.ParkingSlot;
import com.parkgrid.parking.service.ParkingSlotService;

@RestController
@RequestMapping("/parking/slots")
public class ParkingSlotController {

    private final ParkingSlotService parkingSlotService;

    public ParkingSlotController(ParkingSlotService parkingSlotService) {
        this.parkingSlotService = parkingSlotService;
    }

    // Create parking slot inside a zone
    @PostMapping("/zone/{zoneId}")
    public ResponseEntity<ParkingSlot> createSlot(
            @PathVariable Long zoneId,
            @RequestBody ParkingSlot slot) {

        return ResponseEntity.ok(
                parkingSlotService.createSlot(zoneId, slot)
        );
    }

    // Get all parking slots
    @GetMapping
    public ResponseEntity<List<ParkingSlot>> getAllSlots() {

        return ResponseEntity.ok(
                parkingSlotService.getAllSlots()
        );
    }

    // Get parking slot by ID
    @GetMapping("/{id}")
    public ResponseEntity<ParkingSlot> getSlotById(
            @PathVariable Long id) {

        return parkingSlotService.getSlotById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get all slots in a particular zone
    @GetMapping("/zone/{zoneId}")
    public ResponseEntity<List<ParkingSlot>> getSlotsByZone(
            @PathVariable Long zoneId) {

        return ResponseEntity.ok(
                parkingSlotService.getSlotsByZone(zoneId)
        );
    }

    // Get available slots in a particular zone
    @GetMapping("/zone/{zoneId}/available")
    public ResponseEntity<List<ParkingSlot>> getAvailableSlots(
            @PathVariable Long zoneId) {

        return ResponseEntity.ok(
                parkingSlotService.getAvailableSlots(zoneId)
        );
    }

    // Update parking slot status
    @PutMapping("/{id}/status")
    public ResponseEntity<ParkingSlot> updateSlotStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return ResponseEntity.ok(
                parkingSlotService.updateSlotStatus(id, status)
        );
    }

    // Delete parking slot
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSlot(
            @PathVariable Long id) {

        parkingSlotService.deleteSlot(id);

        return ResponseEntity.noContent().build();
    }
}