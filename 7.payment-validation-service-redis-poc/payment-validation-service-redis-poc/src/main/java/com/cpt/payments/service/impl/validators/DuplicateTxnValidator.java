package com.cpt.payments.service.impl.validators;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.cpt.payments.constants.ErrorCodeEnum;
import com.cpt.payments.dao.MerchantPaymentDAO;
import com.cpt.payments.dto.PaymentRequestDTO;
import com.cpt.payments.exception.ValidationException;
import com.cpt.payments.service.Validator;
import com.google.gson.Gson;

@Service
public class DuplicateTxnValidator implements Validator {

	@Autowired
	private Gson gson;
	
	@Autowired
	private MerchantPaymentDAO merchantPaymentDAO;
	
	@Override
	public void doValidate(PaymentRequestDTO request) {
		System.out.println("MerchantPaymentDAO.doValidate invoked|request:" + request);
		
		String merchantTransactionReference = 
				request.getPayment().getMerchantTxnRef(); 
		
		if(merchantTransactionReference == null) {
			merchantTransactionReference = "";
		} 
		
		merchantTransactionReference = merchantTransactionReference.trim();
		
		if(merchantTransactionReference.isEmpty()) {
			//error IS EMPTY.. prov 
			ValidationException valEx = new ValidationException(
					ErrorCodeEnum.MERCHANT_TXN_REF_EMPTY.getErrorCode(), 
					ErrorCodeEnum.MERCHANT_TXN_REF_EMPTY.getErrormessage(), 
					HttpStatus.BAD_REQUEST);

			System.out.println("Received Empty MERCHANT_TXN_REF_EMPTY valEx:" + valEx);

			throw valEx;
		}
		
		String transactionRequest = gson.toJson(request);
		
		System.out.println("About to make DB call"
				+ "||merchantTransactionReference:" + merchantTransactionReference
				+ "|transactionRequest:" + transactionRequest);
		
		merchantPaymentDAO.insertMerchantPaymentRequest(
				merchantTransactionReference, 
				transactionRequest);
		
		System.out.println("DuplicateTxnValidator SUCCESSFUL");
	}

}
