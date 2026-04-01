package com.cpt.payments.pojo.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Params {
	
	@JsonProperty("Signature")
	private String signature;

	@JsonProperty("UUID")
	private String uuid;

	@JsonProperty("Data")
	private Data data;

	public String getSignature() {
		return signature;
	}

	public void setSignature(String signature) {
		this.signature = signature;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public Data getData() {
		return data;
	}

	public void setData(Data data) {
		this.data = data;
	}

	@Override
	public String toString() {
		return "Params [signature=" + signature + ", uuid=" + uuid + ", data=" + data + "]";
	}
}
