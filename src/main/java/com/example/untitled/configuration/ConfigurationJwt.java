package com.example.untitled.configuration;

import lombok.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigurationJwt {

    @Value("${spring.security.oauth2.resourceserver.jwt.secret-key}")
    private String secretValue;



}
