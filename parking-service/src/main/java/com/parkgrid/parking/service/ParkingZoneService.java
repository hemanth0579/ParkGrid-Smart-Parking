package com.parkgrid.parking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.parkgrid.parking.entity.ParkingZone;
import com.parkgrid.parking.repository.ParkingZoneRepository;

@Service
public class ParkingZoneService {

    private final ParkingZoneRepository parkingZoneRepository;

    public ParkingZoneService(ParkingZoneRepository parkingZoneRepository) {
        this.parkingZoneRepository = parkingZoneRepository;
    }

    // Create parking zone
    public ParkingZone createZone(ParkingZone zone) {

        if (zone.getAvailableSlots() == null) {
            zone.setAvailableSlots(zone.getTotalSlots());
        }

        return parkingZoneRepository.save(zone);
    }

    // Get all parking zones
    public List<ParkingZone> getAllZones() {
        return parkingZoneRepository.findAll();
    }

    // Get zone by ID
    public Optional<ParkingZone> getZoneById(Long id) {
        return parkingZoneRepository.findById(id);
    }

    // Update parking zone
    public ParkingZone updateZone(Long id, ParkingZone updatedZone) {

        ParkingZone existingZone =
                parkingZoneRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Parking zone not found"));

        existingZone.setZoneName(updatedZone.getZoneName());
        existingZone.setLocation(updatedZone.getLocation());
        existingZone.setTotalSlots(updatedZone.getTotalSlots());
        existingZone.setAvailableSlots(updatedZone.getAvailableSlots());

        return parkingZoneRepository.save(existingZone);
    }

    // Delete parking zone
    public void deleteZone(Long id) {

        if (!parkingZoneRepository.existsById(id)) {
            throw new RuntimeException("Parking zone not found");
        }

        parkingZoneRepository.deleteById(id);
    }
}