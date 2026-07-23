package com.keeper.sdk.config;


import com.keeper.sdk.config.properties.ConfigProperties;
import com.keeper.sdk.config.properties.RedisProperties;
import com.keeper.sdk.dto.response.CustomerResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.RedisSentinelConfiguration;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.jedis.JedisClientConfiguration;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.repository.configuration.EnableRedisRepositories;
import org.springframework.data.redis.serializer.GenericJacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.util.StringUtils;
import tools.jackson.databind.ObjectMapper;

@Configuration
@EnableRedisRepositories
public class RedisConfiguration {

    @Bean
    public RedisProperties redisProperties() {
        return new RedisProperties();
    }

    @Bean
    public JedisConnectionFactory connectionFactory(
            RedisProperties redisProperties, ConfigProperties configProperties) {
        if (StringUtils.hasText(redisProperties.getSentinelMaster())) {
            RedisSentinelConfiguration sentinelConfig = new RedisSentinelConfiguration();
            sentinelConfig.master(redisProperties.getSentinelMaster());
            for (String node : redisProperties.getSentinelNodes().split(",")) {
                String[] split = node.split(":");
                sentinelConfig.sentinel(split[0], Integer.parseInt(split[1]));
            }
            return new JedisConnectionFactory(sentinelConfig);
        } else {
            RedisStandaloneConfiguration configuration = new RedisStandaloneConfiguration();
            configuration.setHostName(redisProperties.getHost());
            configuration.setPort(redisProperties.getPort());
            if (redisProperties.isEnabledVault() && StringUtils.hasText(configProperties.getRedisPassword())) {
                configuration.setPassword(configProperties.getRedisPassword());
            }
            if (redisProperties.isEnabledRedisPassword()
                    && !redisProperties.isEnabledVault()
                    && StringUtils.hasText(redisProperties.getPassword())) {
                configuration.setPassword(redisProperties.getPassword());
            }
            if (redisProperties.isEnabledSSL()) {
                JedisClientConfiguration jedisClientConfiguration = JedisClientConfiguration.builder()
                        .useSsl()
                        .and()
                        .usePooling()
                        .build();
                return new JedisConnectionFactory(configuration, jedisClientConfiguration);
            }

            return new JedisConnectionFactory(configuration);
        }
    }

    @Bean
    public RedisTemplate<String, Object> redisTemplate(
            RedisConnectionFactory redisConnectionFactory, ObjectMapper objectMapper) {
        RedisTemplate<String, Object> redisTemplate = new RedisTemplate<>();
        GenericJacksonJsonRedisSerializer jsonSerializer = new GenericJacksonJsonRedisSerializer(objectMapper);
        redisTemplate.setConnectionFactory(redisConnectionFactory);
        redisTemplate.setKeySerializer(new StringRedisSerializer());
        redisTemplate.setValueSerializer(jsonSerializer);
        redisTemplate.setHashKeySerializer(new StringRedisSerializer());
        redisTemplate.setHashValueSerializer(jsonSerializer);
        redisTemplate.afterPropertiesSet();
        return redisTemplate;
    }

    @Bean(name = "responseMessageCodeRedisTemplate")
    public RedisTemplate<String, CustomerResponse> responseMessageCodeRedisTemplate(
            ObjectMapper objectMapper, RedisConnectionFactory redisConnectionFactory) {
        RedisTemplate<String, CustomerResponse> redisTemplate = new RedisTemplate<>();
        JacksonJsonRedisSerializer<CustomerResponse> serializer =
                new JacksonJsonRedisSerializer<>(objectMapper, CustomerResponse.class);
        redisTemplate.setConnectionFactory(redisConnectionFactory);
        redisTemplate.setKeySerializer(new StringRedisSerializer());
        redisTemplate.setValueSerializer(serializer);
        redisTemplate.setHashKeySerializer(new StringRedisSerializer());
        redisTemplate.setHashValueSerializer(serializer);
        return redisTemplate;
    }

}