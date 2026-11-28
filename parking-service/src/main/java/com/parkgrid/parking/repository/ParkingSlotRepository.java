package com.parkgrid.parking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.parkgrid.parking.entity.ParkingSlot;

public interface ParkingSlotRepository extends JpaRepository<ParkingSlot, Long> {

    List<ParkingSlot> findByParkingZoneId(Long zoneId);

    List<ParkingSlot> findByStatus(String status);

    List<ParkingSlot> findByParkingZoneIdAndStatus(
            Long zoneId, String status);
}