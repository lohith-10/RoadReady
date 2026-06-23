package com.hexaware.roadready.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.roadready.dto.PaymentDTO;
import com.hexaware.roadready.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

	@Autowired
	private PaymentService paymentService;

	@PostMapping("/add")
	public PaymentDTO addPayment(@RequestBody PaymentDTO dto) {
	    return paymentService.addPayment(dto);
	}

	@PutMapping("/update/{paymentId}")
	public PaymentDTO updatePayment(@PathVariable Long paymentId,
	                                @RequestBody PaymentDTO dto) {
	    return paymentService.updatePayment(paymentId, dto);
	}

	@GetMapping("/{paymentId}")
	public PaymentDTO getPaymentById(@PathVariable Long paymentId) {
	    return paymentService.getPaymentById(paymentId);
	}

	@GetMapping("/all")
	public List<PaymentDTO> getAllPayments() {
	    return paymentService.getAllPayments();
	}

	@DeleteMapping("/delete/{paymentId}")
	public void deletePayment(@PathVariable Long paymentId) {
	    paymentService.deletePayment(paymentId);
	}
}