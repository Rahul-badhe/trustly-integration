package com.cpt.payments.service;

import com.cpt.payments.pojo.request.DepositRequest;
import com.cpt.payments.pojo.response.TrustlyCoreResponse;

public interface PaymentService {

	TrustlyCoreResponse initiatePayment(DepositRequest trustlyProviderRequest);

	void processPayment(String paymentId, String success);

}
