package com.cpt.payments.pojo.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DepositRequest {
    
	@JsonProperty("method")
    private String method;

    @JsonProperty("params")
    private Params params;

    @JsonProperty("version")
    private String version;

	public String getMethod() {
		return method;
	}

	public void setMethod(String method) {
		this.method = method;
	}

	public Params getParams() {
		return params;
	}

	public void setParams(Params params) {
		this.params = params;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	@Override
	public String toString() {
		return "DepositRequest [method=" + method + ", params=" + params + ", version=" + version + "]";
	}
}