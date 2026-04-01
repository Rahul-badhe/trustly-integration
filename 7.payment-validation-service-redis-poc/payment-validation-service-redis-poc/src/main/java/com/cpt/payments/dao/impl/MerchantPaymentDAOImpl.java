package com.cpt.payments.dao.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.cpt.payments.constants.Constants;
import com.cpt.payments.constants.ErrorCodeEnum;
import com.cpt.payments.dao.MerchantPaymentDAO;
import com.cpt.payments.dto.MerchantPaymentRequest;
import com.cpt.payments.exception.ValidationException;

@Repository
public class MerchantPaymentDAOImpl implements MerchantPaymentDAO {

	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Override
	public void insertMerchantPaymentRequest(
			String merchantTransactionReference, String transactionRequest) {

		System.out.println("insertMerchantPaymentRequest"
				+ "||merchantTransactionReference:" + merchantTransactionReference 
				+ "|transactionRequest:" + transactionRequest);

		String sql = "INSERT INTO validations.merchant_payment_request "
				+ "(merchantTransactionReference, transactionRequest) " +
				"VALUES (:merchantTransactionReference, :transactionRequest)";

		MapSqlParameterSource params = new MapSqlParameterSource();
		params.addValue("merchantTransactionReference", merchantTransactionReference);
		params.addValue("transactionRequest", transactionRequest);

		try {
			int rowCount = namedParameterJdbcTemplate.update(
					sql, 
					params);

			if(rowCount == Constants.MERCHANT_INSERT_SUCCESS_COUNT) {
				System.out.println("Data inserted in DB");
			} else {
				System.err.println("Unable to store data in DB");
			}

		} catch(DuplicateKeyException dex) {
			System.out.println("Unable to save merchant Payment request in DB|" + dex);

			ValidationException valEx = new ValidationException(
					ErrorCodeEnum.DUPLICATE_TXN_ERROR.getErrorCode(), 
					ErrorCodeEnum.DUPLICATE_TXN_ERROR.getErrormessage(), 
					HttpStatus.BAD_REQUEST);

			System.out.println("Throwing exception valEx:" + valEx);

			throw valEx;
		} 
	}

	@Override
	public MerchantPaymentRequest findByMerchantTransactionReference(String merchantTransactionReference) {
		String sql = "SELECT * FROM validations.merchant_payment_request "
				+ "WHERE merchantTransactionReference = :merchantTransactionReference";

		MapSqlParameterSource params = new MapSqlParameterSource();
		params.addValue("merchantTransactionReference", merchantTransactionReference);

		MerchantPaymentRequest objectFromDB = namedParameterJdbcTemplate.queryForObject(
				sql, 
				params, 
				new BeanPropertyRowMapper<>(MerchantPaymentRequest.class));

		System.out.println("merchantTransactionReference:" + merchantTransactionReference 
				+ "|objectFromDB:" + objectFromDB);

		return objectFromDB;
	}
}
