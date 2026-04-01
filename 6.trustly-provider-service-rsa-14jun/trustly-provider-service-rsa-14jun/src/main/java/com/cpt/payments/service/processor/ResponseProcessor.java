package com.cpt.payments.service.processor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.cpt.payments.dto.PaymentResponseDTO;
import com.cpt.payments.trustly.res.ResultData;
import com.cpt.payments.trustly.res.TrustlyResponse;
import com.google.gson.Gson;

@Component
public class ResponseProcessor {

	@Autowired
	Gson gson;
	
	public PaymentResponseDTO processResponse(ResponseEntity<String> apiResponse) {
		
		if(apiResponse == null) {
			//TODO 
			// throw custom exception with proper errorcode & errormessage
			// write global exceptionhandler, to capture & return, response object with proper code/message & http status
			throw new RuntimeException();//TODO to complete the flow.
		}
		
		// request is not null;
		
		if(apiResponse.getStatusCode() == HttpStatus.OK) {// There is possiblity of success
			TrustlyResponse trustlyPaymentResponse = gson.fromJson(apiResponse.getBody(), TrustlyResponse.class);
			
			System.out.println("Received 200 SUCCESS response "
					+ "trustlyPaymentResponse:" + trustlyPaymentResponse);
			
			if(trustlyPaymentResponse != null 
					&& trustlyPaymentResponse.getResult() != null
					&& trustlyPaymentResponse.getResult().getData() != null
					&& trustlyPaymentResponse.getResult().getData().getUrl() != null
					&& !trustlyPaymentResponse.getResult().getData().getUrl().trim().isEmpty()) {
				System.out.println("Got Successful response from Trustly");
			
				
				//TODO verify the signature
				
				ResultData responseData = trustlyPaymentResponse.getResult().getData();
				PaymentResponseDTO response = PaymentResponseDTO.builder()
						.redirectUrl(responseData.getUrl())
						.paymentId(responseData.getOrderid())
						.build();
				
				System.out.println("returning response:" + response);
				return response;
			}
		}
		
		
		
		System.out.println("FAILED response from Trustly.");
		throw new RuntimeException();//TODO
		
	}

}
