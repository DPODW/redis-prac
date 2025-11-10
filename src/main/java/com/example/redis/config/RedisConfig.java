package com.example.redis.config;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;


@Configurable
public class RedisConfig {

    @Value("${spring.data.redis.host}")
    private String host;

    @Value("${spring.data.redis.port}")
    private int port;

    @Value("${spring.data.redis.password}")
    private String password;
    //비밀번호는 필수 x

    @Bean
    public RedisConnectionFactory redisConnectionFactory(){
        //redis client [Lettuce] 에 호스트 정보와 포트번호 전달
        return new LettuceConnectionFactory(host, port);
    }


    @Bean
    public RedisTemplate<?, ?> redisTemplate() {
        RedisTemplate<?, ?> redisTemplate = new RedisTemplate<>();
        redisTemplate.setConnectionFactory(redisConnectionFactory());
        return redisTemplate;
        /*
        * 예제에선 매개 변수로 무엇이 올지 모르니, 제네릭 타입을 와일드 카드로 한것 같은데
        * RedisTemplate 에서는 Integer 같은 타입을 허용하지 않음 (직렬화 문제)
        * 고로, 보통 String 타입을 사용함.
        *
        * 와일드 카드를 사용하면, 내부적으로 RedisTemplate<Object, Object>로 타입이 설정되고,
        * 계속 캐스팅해야 하는 비효율이 발생할수도 있다고 생각함...
        * */

    }



}
