package com.cpt.payments.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cpt.payments.service.RedisService;

@RestController
@RequestMapping("/redis")
public class RedisController {
    
	private RedisService redisService;

    public RedisController(RedisService redisService) {
        this.redisService = redisService;
    }
    
    @PostMapping("/add/{key}")
    public void addValueToList(@PathVariable String key, 
    		@RequestParam String value) {
        redisService.addValueToList(key, value);
    }

    @GetMapping("/get/{key}")
    public List<String> getAllValuesFromList(@PathVariable String key) {
        return redisService.getAllValuesFromList(key);
    }
}

