package com.example.redis;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.redis.DataRedisTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;


@DataRedisTest
@Slf4j
public class RedisTemplateTest {

    private RedisTemplate<String, String> redisTemplate;

    @Autowired
    public RedisTemplateTest(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Test
    void redisTemplateString(){
        ValueOperations<String, String> valueOperations = redisTemplate.opsForValue();

        String key = "hello";
        valueOperations.set(key, "world");
    }


}
