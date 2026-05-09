package com.example.paymentService.Repository;

import com.example.paymentService.Entity.PaymentTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<PaymentTransaction, Long> {
    boolean existsByBookingId(String bookingId);
}
