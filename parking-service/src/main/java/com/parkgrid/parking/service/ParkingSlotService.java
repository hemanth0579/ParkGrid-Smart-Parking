package com.parkgrid.parking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.parkgrid.parking.entity.ParkingSlot;
import com.parkgrid.parking.entity.ParkingZone;
import com.parkgrid.parking.repository.ParkingSlotRepository;
import com.parkgrid.parking.repository.ParkingZoneRepository;

@Service
public class ParkingSlotService {

    private final ParkingSlotRepository parkingSlotRepository;
    private final ParkingZoneRepository parkingZoneRepository;

    public ParkingSlotService(ParkingSlotRepository parkingSlotRepository,
                              ParkingZoneRepository parkingZoneRepository) {
        this.parkingSlotRepository = parkingSlotRepository;
        this.parkingZoneRepository = parkingZoneRepository;
    }

    @Transactional
    public ParkingSlot createSlot(Long zoneId, ParkingSlot slot) {

        ParkingZone zone = parkingZoneRepository.findById(zoneId)
                .orElseThrow(() -> new RuntimeException("Parking zone not found"));

        if (slot.getStatus() == null || slot.getStatus().isBlank()) {
            slot.setStatus("AVAILABLE");
        }

        slot.setParkingZone(zone);

        ParkingSlot savedSlot = parkingSlotRepository.save(slot);

        // Update available slot count
        long availableCount = parkingSlotRepository
                .findByParkingZoneIdAndStatus(zoneId, "AVAILABLE")
                .size();

        zone.setAvailableSlots((int) availableCount);
        parkingZoneRepository.save(zone);

        return savedSlot;
    }

    public List<ParkingSlot> getAllSlots() {
        return parkingSlotRepository.findAll();
    }

    public Optional<ParkingSlot> getSlotById(Long id) {
        return parkingSlotRepository.findById(id);
    }

    public List<ParkingSlot> getSlotsByZone(Long zoneId) {
        return parkingSlotRepository.findByParkingZoneId(zoneId);
    }

    public List<ParkingSlot> getAvailableSlots(Long zoneId) {
        return parkingSlotRepository
                .findByParkingZoneIdAndStatus(zoneId, "AVAILABLE");
    }

    @Transactional
    public ParkingSlot updateSlotStatus(Long id, String newStatus) {

        ParkingSlot slot = parkingSlotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parking slot not found"));

        slot.setStatus(newStatus);

        ParkingSlot updatedSlot = parkingSlotRepository.save(slot);

        // Recalculate available slots
        ParkingZone zone = slot.getParkingZone();

        long availableCount = parkingSlotRepository
                .findByParkingZoneIdAndStatus(
                        zone.getId(), "AVAILABLE")
                .size();

        zone.setAvailableSlots((int) availableCount);
        parkingZoneRepository.save(zone);

        return updatedSlot;
    }

    @Transactional
    public void deleteSlot(Long id) {

        ParkingSlot slot = parkingSlotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parking slot not found"));

        Long zoneId = slot.getParkingZone().getId();

        parkingSlotRepository.deleteById(id);

        // Recalculate available slots
        ParkingZone zone = parkingZoneRepository.findById(zoneId)
                .orElseThrow(() -> new RuntimeException("Parking zone not found"));

        long availableCount = parkingSlotRepository
                .findByParkingZoneIdAndStatus(
                        zoneId, "AVAILABLE")
                .size();

        zone.setAvailableSlots((int) availableCount);
        parkingZoneRepository.save(zone);
    }
}