package com.example.untitled.controller;

import com.example.untitled.dto.UserRequest;
import com.example.untitled.dto.UserResponse;
import com.example.untitled.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
@Slf4j
public class UserController {

    private final UserService userService;

    @PostMapping("/user")

    public ResponseEntity<UserResponse> createUser(@RequestBody @Valid UserRequest userRequest) {
        UserResponse user = userService.saveHuman(userRequest);
        log.info("Создан пользователь: {}", user);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/user{id}")

    public ResponseEntity<UserResponse> getUser(@PathVariable UUID id) {

        UserResponse userResponse = userService.findByIdUser(id);
        log.info("Получен пользователь с id: {}, {} ",id, userResponse);
        return ResponseEntity.ok(userResponse);
    }

    @PutMapping("/user{id}")

    public ResponseEntity<UserResponse> updateUser(@PathVariable UUID id, @RequestBody @Valid UserRequest userRequest) {

        UserResponse userResponse = userService.updateHuman(userRequest,id);
        log.info("Изменен пользователь: {} ", userResponse);
        return  ResponseEntity.ok(userResponse);
    }

    @GetMapping("/users")

    public ResponseEntity<List<UserResponse>> getAllUsers() {

        List<UserResponse> userResponses = userService.findAllUsers();
        log.info("Получены все пользователи: {}", userResponses);
        return  ResponseEntity.ok(userResponses);
    }


    @DeleteMapping("/user{id}")

    public void deleteUser(@PathVariable UUID id) {

        userService.deleteUser(id);
    }
}
