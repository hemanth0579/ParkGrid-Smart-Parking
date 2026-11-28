package com.parkgrid.billing.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.parkgrid.billing.entity.Billing;
import com.parkgrid.billing.service.BillingService;

@RestController
@RequestMapping("/billing")
public class BillingController {

    private final BillingService billingService;

    public BillingController(BillingService billingService) {
        this.billingService = billingService;
    }

    @PostMapping
    public ResponseEntity<Billing> createBill(@RequestBody Billing billing) {
        return ResponseEntity.ok(billingService.createBill(billing));
    }

    @GetMapping
    public ResponseEntity<List<Billing>> getAllBills() {
        return ResponseEntity.ok(billingService.getAllBills());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Billing> getBillById(@PathVariable Long id) {
        return ResponseEntity.ok(billingService.getBillById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Billing>> getBillsByUser(
            @PathVariable Long userId) {
        return ResponseEntity.ok(billingService.getBillsByUser(userId));
    }

    @GetMapping("/booking/{bookingId}")
    public ResponseEntity<List<Billing>> getBillsByBooking(
            @PathVariable Long bookingId) {
        return ResponseEntity.ok(billingService.getBillsByBooking(bookingId));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Billing> updatePaymentStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return ResponseEntity.ok(
                billingService.updatePaymentStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBill(@PathVariable Long id) {
        billingService.deleteBill(id);
        return ResponseEntity.ok("Billing record deleted successfully");
    }
}