package com.cpt.payments.trustly.res;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrustlyResponse {

	private Result result;
    private String version;
}
