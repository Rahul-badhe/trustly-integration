package com.cpt.payments.dao;

import com.cpt.payments.dto.MerchantPaymentRequest;

public interface MerchantPaymentDAO {

	void insertMerchantPaymentRequest(
			String merchantTransactionReference, 
			String transactionRequest);
	
	MerchantPaymentRequest findByMerchantTransactionReference(
			String merchantTransactionReference);
	
}
