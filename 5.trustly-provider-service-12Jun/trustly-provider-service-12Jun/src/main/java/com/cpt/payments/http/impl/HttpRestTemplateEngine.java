package com.cpt.payments.http.impl;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.cpt.payments.http.HttpRequest;
import com.cpt.payments.http.HttpServiceEngine;

@Component
public class HttpRestTemplateEngine implements HttpServiceEngine {

	@Override
	public ResponseEntity<String> execute(HttpRequest httpRequest) {
		// TODO Auto-generated method stub
		return null;
	}

}
