package com.cpt.payments.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationContext;
import org.springframework.test.util.ReflectionTestUtils;

import com.cpt.payments.dto.PaymentResponseDTO;
import com.cpt.payments.service.Validator;

@ExtendWith(MockitoExtension.class)
public class PaymentServiceImplTest {
	
	@Mock
	Validator validationBean;
	
	@Mock
	private ApplicationContext appContext;

	@InjectMocks
	PaymentServiceImpl paymentServiceImpl;
	
	@Test
	public void validateAndInitiateSuccess() {
		System.out.println("PaymentServiceImplTest.validateAndInitiateSuccess()|"
				+ "paymentServiceImpl:" + paymentServiceImpl);
		
		//Arrange data
		ReflectionTestUtils.setField(
				paymentServiceImpl, 
				"validatorRules", 
				"VALIDATION_CHECK2,REQUEST_STRUCTURE_VALIDATION");
		
		when(appContext.getBean(any(Class.class))).thenReturn(validationBean);

		PaymentResponseDTO response = paymentServiceImpl.validateAndInitiate(null);
		
		
		//Verify
		assertNotNull(response);
		assertEquals("https://www.google.com/", response.getRedirectUrl());
		
		verify(validationBean, times(2)).doValidate(null);
		
	}
	
}
