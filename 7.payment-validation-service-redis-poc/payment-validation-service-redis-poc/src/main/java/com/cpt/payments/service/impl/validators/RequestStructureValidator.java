package com.cpt.payments.service.impl.validators;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.cpt.payments.constants.ErrorCodeEnum;
import com.cpt.payments.dto.PaymentRequestDTO;
import com.cpt.payments.exception.ValidationException;
import com.cpt.payments.service.Validator;

@Service
public class RequestStructureValidator implements Validator {

	/**
	 * When failure is encounterd, this method throws an exception.
	 * If this method runs successfully, means validation check passed.
	 */
	@Override
	public void doValidate(PaymentRequestDTO request) {
		System.out.println("RequestStructureValidator.doValidate invoked||request:" + request);

		if(request == null 
				|| request.getUser() == null
				|| request.getPayment() == null) {
			System.out.println("Invalid request. Received null inputs||request:" + request);

			ValidationException valEx = new ValidationException(
					ErrorCodeEnum.REQUEST_STRUCTURE_INVALID.getErrorCode(), 
					ErrorCodeEnum.REQUEST_STRUCTURE_INVALID.getErrormessage(), 
					HttpStatus.BAD_REQUEST);

			System.out.println("RequestStructureValidator validation. "
					+ "Throwing exception valEx:" + valEx);

			throw valEx;
		}

		System.out.println("RequestStructureValidator passed SUCCESSFUL");
	}

}
