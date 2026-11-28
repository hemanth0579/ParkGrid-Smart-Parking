package com.parkgrid.parking.entity;

import jakarta.persistence.*;

@Entity
public class ParkingSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String slotNumber;

    private String vehicleType;

    private String status;

    @ManyToOne
    @JoinColumn(name = "zone_id")
    private ParkingZone parkingZone;

    public ParkingSlot() {
    }

    public ParkingSlot(String slotNumber, String vehicleType,
                       String status, ParkingZone parkingZone) {
        this.slotNumber = slotNumber;
        this.vehicleType = vehicleType;
        this.status = status;
        this.parkingZone = parkingZone;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSlotNumber() {
        return slotNumber;
    }

    public void setSlotNumber(String slotNumber) {
        this.slotNumber = slotNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public ParkingZone getParkingZone() {
        return parkingZone;
    }

    public void setParkingZone(ParkingZone parkingZone) {
        this.parkingZone = parkingZone;
    }
}