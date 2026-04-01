package com.cpt.payments.service;

import java.util.List;

import org.springframework.data.redis.core.ListOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisService {
    private final RedisTemplate<String, String> redisTemplate;
    private final ListOperations<String, String> listOperations;

    public RedisService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
        this.listOperations = redisTemplate.opsForList();
    }

    public void addValueToList(String key, String value) {
        listOperations.rightPush(key, value);
    }

    public List<String> getAllValuesFromList(String key) {
        return listOperations.range(key, 0, -1);
    }
}
