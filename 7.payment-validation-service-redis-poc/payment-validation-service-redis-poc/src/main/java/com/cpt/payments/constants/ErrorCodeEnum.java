package com.cpt.payments.constants;

public enum ErrorCodeEnum {

	GENERIC_ERROR(10000, "Unable to process your request, please try again later."),
	REQUEST_STRUCTURE_INVALID(10001, "Invalid Request, please provider 'user' & 'payment' in request"),
	
	SIGNATURE_GENERATION_ERROR(10002, "Failure generating Signature"),
	SIGNATURE_INVALID_ERROR(10003, "Invalid Signature, Cannot process request"),
	
	DUPLICATE_TXN_ERROR(10004, "Invalid Request, Duplicate 'merchantTxnRefer'"),
	MERCHANT_TXN_REF_EMPTY(10005, "Invalid Request, null merchantTxnRef received");
	
	private final int errorCode;
    private final String errormessage;
    
    ErrorCodeEnum(int errorCode, String errormessage) {
    	this.errorCode = errorCode;
    	this.errormessage = errormessage;
    }
    
    public int getErrorCode() {
		return errorCode;
	}
    
    public String getErrormessage() {
		return errormessage;
	}

}
