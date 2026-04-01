package com.cpt.payments.pojo;

import lombok.Data;

@Data
public class Payment {
    private String merchantTxnRef;
    private String currency;
    private String country;
    private String locale;
    private String shopperStatement;
    private String successURL;
    private String failureUrl;
    private String amount;
    private String paymentMethod;
    private String paymentType;
    private String providerId;

    public Payment() {
    }

	@Override
    public String toString() {
        return "Payment{" +
                "merchantTxnRef='" + merchantTxnRef + '\'' +
                ", currency='" + currency + '\'' +
                ", country='" + country + '\'' +
                ", locale='" + locale + '\'' +
                ", shopperStatement='" + shopperStatement + '\'' +
                ", successURL='" + successURL + '\'' +
                ", failureUrl='" + failureUrl + '\'' +
                ", amount=" + amount +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", paymentType='" + paymentType + '\'' +
                ", providerId='" + providerId + '\'' +
                '}';
    }
}
