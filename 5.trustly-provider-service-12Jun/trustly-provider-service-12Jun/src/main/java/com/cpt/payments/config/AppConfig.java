package com.cpt.payments.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cpt.payments.utils.GsonFieldNamingStrategyJsonProperty;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

@Configuration
public class AppConfig {

	@Bean
	public ModelMapper getModelMapper() {
		return new ModelMapper();
	}
	
	@Bean
	public Gson createGson() {
        return new GsonBuilder()
                .setFieldNamingStrategy(new GsonFieldNamingStrategyJsonProperty())
                .create();
    }

}
