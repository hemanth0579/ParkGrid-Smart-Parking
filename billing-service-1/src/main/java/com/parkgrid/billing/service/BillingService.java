package com.parkgrid.billing.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.parkgrid.billing.entity.Billing;
import com.parkgrid.billing.repository.BillingRepository;

@Service
public class BillingService {

    private final BillingRepository billingRepository;

    public BillingService(BillingRepository billingRepository) {
        this.billingRepository = billingRepository;
    }

    public Billing createBill(Billing billing) {
        billing.setPaymentStatus("PENDING");
        billing.setPaymentDate(LocalDateTime.now());

        return billingRepository.save(billing);
    }

    public List<Billing> getAllBills() {
        return billingRepository.findAll();
    }

    public Billing getBillById(Long id) {
        return billingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found"));
    }

    public List<Billing> getBillsByUser(Long userId) {
        return billingRepository.findByUserId(userId);
    }

    public List<Billing> getBillsByBooking(Long bookingId) {
        return billingRepository.findByBookingId(bookingId);
    }

    public Billing updatePaymentStatus(Long id, String status) {
        Billing billing = getBillById(id);
        billing.setPaymentStatus(status);
        return billingRepository.save(billing);
    }

    public void deleteBill(Long id) {
        billingRepository.deleteById(id);
    }
}