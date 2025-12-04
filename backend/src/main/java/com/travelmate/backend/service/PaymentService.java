package com.travelmate.backend.service;

import com.travelmate.backend.entity.Payment;
import com.travelmate.backend.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public List<Payment> getAll() {
        return paymentRepository.findAll();
    }

    public Payment getById(Long id) {
        return paymentRepository.findById(id).orElse(null);
    }

    public void markAsPaid(Long id) {
        Payment p = getById(id);
        if (p != null) {
            p.setStatus("Paid");
            p.setPaymentDate(new Date());
            paymentRepository.save(p);
        }
    }

    public void refund(Long id) {
        Payment p = getById(id);
        if (p != null) {
            p.setStatus("Refunded");
            p.setPaymentDate(new Date());
            paymentRepository.save(p);
        }
    }
}
