package com.example.untitled.service;

import com.example.untitled.dto.UserRequest;
import com.example.untitled.dto.UserResponse;
import com.example.untitled.entity.User;
import com.example.untitled.exception.UserNotFoundException;
import com.example.untitled.mapper.UserDefaultMapper;
import com.example.untitled.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private UserDefaultMapper userMapper;

    public UserResponse saveHuman(UserRequest userRequest) {
        User user = userMapper.userRequestToUser(userRequest);
        userRepository.save(user);
        return userMapper.userToUserResponse(user);
    }

    public User updateHuman (UserRequest userRequest, UUID id) {
        User user = userRepository
                .findById(id)
                .orElseThrow(() -> new UserNotFoundException("Пользователь с указанным " + id + " не найден"));
        return userRepository.save(user);
    }

    public User findByIdUser (UUID id) {

        User user = userRepository
                .findById(id)
                .orElseThrow(() -> new UserNotFoundException("Пользователь с указанным " + id + " не найден"));
        return user;
    }

    public List<User> findAllUsers () {

      return userRepository.findAll();
    }

    public void deleteUser (UUID id) {

        userRepository.deleteById(id);
    }
}
