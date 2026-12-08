package com.example.untitled.controller;

import com.example.untitled.dto.UserRequest;
import com.example.untitled.dto.UserResponse;
import com.example.untitled.entity.User;
import com.example.untitled.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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

    public User createUser(@RequestBody UserRequest userRequest) {

        User user = userService.saveHuman(userRequest);
        return user;
    }

    @GetMapping("/user{id}")

    public UserResponse getUser(@PathVariable UUID id) {

        return userService.findByIdUser(id);
    }

    @PutMapping("/user{id}")

    public UserResponse updateUser(@PathVariable UUID id, @RequestBody UserRequest userRequest) {

        return userService.updateHuman(userRequest, id);
    }

    @GetMapping("/users")

    public List<User> getAllUsers() {

        return userService.findAllUsers();
    }

    @DeleteMapping("/user{id}")

    public void deleteUser(@PathVariable UUID id) {

        userService.deleteUser(id);
    }
}
