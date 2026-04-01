package com.cpt.payments.trustly.res;

import com.cpt.payments.trustly.req.Attributes;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result {
	private String signature;
    private String uuid;
    private String method;
    private ResultData data;

}
