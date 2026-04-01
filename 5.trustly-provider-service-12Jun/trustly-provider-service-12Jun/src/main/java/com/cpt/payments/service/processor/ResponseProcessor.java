package com.cpt.payments.service.processor;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.cpt.payments.dto.PaymentResponseDTO;

@Component
public class ResponseProcessor {

	public PaymentResponseDTO processResponse(ResponseEntity<String> apiResponse) {
		// TODO Auto-generated method stub
		
		PaymentResponseDTO response = PaymentResponseDTO.builder()
				.redirectUrl("redirect-url")
				.paymentId("trustly-id")
				.build();
		return response;
	}

}
