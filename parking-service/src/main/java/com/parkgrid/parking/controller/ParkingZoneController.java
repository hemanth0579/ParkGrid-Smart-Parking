package com.parkgrid.parking.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.parkgrid.parking.entity.ParkingZone;
import com.parkgrid.parking.service.ParkingZoneService;

@RestController
@RequestMapping("/parking/zones")
public class ParkingZoneController {

    private final ParkingZoneService parkingZoneService;

    public ParkingZoneController(ParkingZoneService parkingZoneService) {
        this.parkingZoneService = parkingZoneService;
    }

    @PostMapping
    public ResponseEntity<ParkingZone> createZone(
            @RequestBody ParkingZone zone) {

        ParkingZone savedZone =
                parkingZoneService.createZone(zone);

        return ResponseEntity.ok(savedZone);
    }

    @GetMapping
    public ResponseEntity<List<ParkingZone>> getAllZones() {

        return ResponseEntity.ok(
                parkingZoneService.getAllZones()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParkingZone> getZoneById(
            @PathVariable Long id) {

        return parkingZoneService.getZoneById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParkingZone> updateZone(
            @PathVariable Long id,
            @RequestBody ParkingZone zone) {

        try {
            return ResponseEntity.ok(
                    parkingZoneService.updateZone(id, zone)
            );
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteZone(
            @PathVariable Long id) {

        try {
            parkingZoneService.deleteZone(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}