package com.example.untitled.redis;

import com.example.untitled.dto.UserMobNumberResponse;
import com.example.untitled.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RedisService {

    private final UserService userService;

    @Cacheable(value = "usersphones", key = "#id")
    public UserMobNumberResponse getOrAddMessage(UUID id) {
        return userService.findByIdUserMobNumber(id);
    }

}
