package com.example.untitled.controller;

import com.example.untitled.dto.UserMobNumberResponse;
import com.example.untitled.redis.RedisService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/redis")
@Slf4j
public class RedisController {

    private final RedisService redisService;

    @GetMapping("/mobnumber")
    public ResponseEntity<UserMobNumberResponse> getMobNumber(@RequestParam UUID id) {
        UserMobNumberResponse userMobNumberResponse = redisService.getOrAddMessage(id);
        log.info("Получен мобильный телефон пользователя: {}", userMobNumberResponse);
        return ResponseEntity.ok(userMobNumberResponse);
    }
}
