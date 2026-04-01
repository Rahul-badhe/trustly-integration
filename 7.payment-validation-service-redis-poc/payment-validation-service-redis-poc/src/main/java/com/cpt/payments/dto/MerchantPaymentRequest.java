package com.cpt.payments.dto;

import java.sql.Timestamp;

public class MerchantPaymentRequest {
    private int id;
    private String merchantTransactionReference;
    private String transactionRequest;
    private Timestamp creationDate;

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMerchantTransactionReference() {
        return merchantTransactionReference;
    }

    public void setMerchantTransactionReference(String merchantTransactionReference) {
        this.merchantTransactionReference = merchantTransactionReference;
    }

    public String getTransactionRequest() {
        return transactionRequest;
    }

    public void setTransactionRequest(String transactionRequest) {
        this.transactionRequest = transactionRequest;
    }

    public Timestamp getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Timestamp creationDate) {
        this.creationDate = creationDate;
    }

	@Override
	public String toString() {
		return "MerchantPaymentRequest [id=" + id + ", merchantTransactionReference=" + merchantTransactionReference
				+ ", transactionRequest=" + transactionRequest + ", creationDate=" + creationDate + "]";
	}
}
