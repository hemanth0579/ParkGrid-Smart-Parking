package com.parkgrid.billing.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.parkgrid.billing.entity.Billing;

@Repository
public interface BillingRepository extends JpaRepository<Billing, Long> {

    List<Billing> findByUserId(Long userId);

    List<Billing> findByBookingId(Long bookingId);
}