package com.example.untitled.configuration;

import com.example.untitled.dto.AutoPartResponse;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

@Configuration
@EnableCaching
public class Configurations {

    @Bean
    public NewTopic createNewTopic () {
        return TopicBuilder.name("auto.events")
                .replicas(1)
                .partitions(3)
                .build();
    }

    @Bean
    public KafkaTemplate<String, AutoPartResponse> kafkaTemplate(ProducerFactory<String,
                                                                AutoPartResponse> producerFactory) {
        return new KafkaTemplate<>(producerFactory);
    }


    @Bean
    public CacheManager cacheManager(RedisConnectionFactory factory) {
        return RedisCacheManager.builder(factory)
                .cacheDefaults(RedisCacheConfiguration.defaultCacheConfig()
                        .serializeValuesWith(RedisSerializationContext.SerializationPair
                                .fromSerializer(new GenericJackson2JsonRedisSerializer())))
                .build();
    }


}
