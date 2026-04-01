package com.cpt.payments.service;

import com.cpt.payments.dto.PaymentRequestDTO;

public interface Validator {
	
	public void doValidate(PaymentRequestDTO request);

}
