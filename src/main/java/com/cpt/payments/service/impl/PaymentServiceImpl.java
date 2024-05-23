package com.cpt.payments.service.impl;

import org.springframework.stereotype.Service;

import com.cpt.payments.dto.PaymentRequestDTO;
import com.cpt.payments.dto.PaymentResponseDTO;
import com.cpt.payments.service.PaymentService;

@Service
public class PaymentServiceImpl implements PaymentService {

	@Override
	public PaymentResponseDTO validateAndInitiate(PaymentRequestDTO request) {
		System.out.println("PaymentServiceImpl received request:" + request);
		
		PaymentResponseDTO response = new PaymentResponseDTO();
		response.setRedirectUrl("https://www.google.com/");
		
		return response;
	}

}
