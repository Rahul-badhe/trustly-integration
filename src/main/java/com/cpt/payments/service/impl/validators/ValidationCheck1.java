package com.cpt.payments.service.impl.validators;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.cpt.payments.constants.ErrorCodeEnum;
import com.cpt.payments.dto.PaymentRequestDTO;
import com.cpt.payments.exception.ValidationException;
import com.cpt.payments.service.Validator;

@Service
public class ValidationCheck1 implements Validator {

	/**
	 * When failure is encounterd, this method throws an exception.
	 * If this method runs successfully, means validation check passed.
	 */
	@Override
	public void doValidate(PaymentRequestDTO request) {
		System.out.println("ValidationCheck1.doValidate invoked");
		
		String name = null;
		
		name.concat("hi");
		
		
		if(request.getPaymentid() < 0) {
			//throw exception
			
			ValidationException valEx = new ValidationException(
					ErrorCodeEnum.CHECK1_ERROR.getErrorCode(), 
					ErrorCodeEnum.CHECK1_ERROR.getErrormessage(), 
					HttpStatus.BAD_REQUEST);
			
			System.out.println("ValidationCheck1 validation failed. "
					+ "Throwing exception valEx:" + valEx 
					+ "|paymentId:" + request.getPaymentid());
			
			throw valEx;
			
		}
		
		System.out.println("ValidationCheck1 passed SUCCESSFUL");
	}

}
