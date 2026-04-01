package com.cpt.payments.pojo.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Attributes {
	
	@JsonProperty("Country")
    private String country;

    @JsonProperty("Locale")
    private String locale;

    @JsonProperty("Currency")
    private String currency;

    @JsonProperty("Amount")
    private String amount;

    @JsonProperty("IP")
    private String ip;

    @JsonProperty("MobilePhone")
    private String mobilePhone;

    @JsonProperty("Firstname")
    private String firstname;

    @JsonProperty("Lastname")
    private String lastname;

    @JsonProperty("Email")
    private String email;

    @JsonProperty("NationalIdentificationNumber")
    private String nationalIdentificationNumber;

    @JsonProperty("SuccessURL")
    private String successURL;

    @JsonProperty("FailURL")
    private String failURL;

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getLocale() {
		return locale;
	}

	public void setLocale(String locale) {
		this.locale = locale;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	public String getMobilePhone() {
		return mobilePhone;
	}

	public void setMobilePhone(String mobilePhone) {
		this.mobilePhone = mobilePhone;
	}

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getNationalIdentificationNumber() {
		return nationalIdentificationNumber;
	}

	public void setNationalIdentificationNumber(String nationalIdentificationNumber) {
		this.nationalIdentificationNumber = nationalIdentificationNumber;
	}

	public String getSuccessURL() {
		return successURL;
	}

	public void setSuccessURL(String successURL) {
		this.successURL = successURL;
	}

	public String getFailURL() {
		return failURL;
	}

	public void setFailURL(String failURL) {
		this.failURL = failURL;
	}

	@Override
	public String toString() {
		return "Attributes [country=" + country + ", locale=" + locale + ", currency=" + currency + ", amount=" + amount
				+ ", ip=" + ip + ", mobilePhone=" + mobilePhone + ", firstname=" + firstname + ", lastname=" + lastname
				+ ", email=" + email + ", nationalIdentificationNumber=" + nationalIdentificationNumber
				+ ", successURL=" + successURL + ", failURL=" + failURL + "]";
	}
}
