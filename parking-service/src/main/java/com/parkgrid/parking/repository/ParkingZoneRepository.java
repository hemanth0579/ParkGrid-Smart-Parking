package com.parkgrid.parking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.parkgrid.parking.entity.ParkingZone;

public interface ParkingZoneRepository extends JpaRepository<ParkingZone, Long> {

}