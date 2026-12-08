package com.example.untitled.service;

import com.example.untitled.dto.UserRequest;
import com.example.untitled.dto.UserResponse;
import com.example.untitled.entity.User;
import com.example.untitled.exception.UserNotFoundException;
import com.example.untitled.mapper.UserDefaultMapper;
import com.example.untitled.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


@Service
@Slf4j
public class UserService {

    private final UserRepository userRepository;
    private final UserDefaultMapper userMapper;

    public UserService(UserRepository userRepository, UserDefaultMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public User saveHuman(UserRequest userRequest) {
        User user = userMapper.userRequestToUser(userRequest);
        User saveuser = userRepository.save(user);
        return saveuser;
    }

    public UserResponse updateHuman(UserRequest userRequest, UUID id) {
        User user = userRepository
                .findById(id)
                .orElseThrow(() -> new UserNotFoundException("Пользователь с указанным " + id + " не найден"));
        if(userRequest.getName() != null) {
            user.setName(userRequest.getName());
        }
        if(userRequest.getSurname() != null) {
            user.setSurname(userRequest.getSurname());
        }
        if(userRequest.getOtchestvo() != null) {
            user.setOtchestvo(userRequest.getOtchestvo());
        }
        if(userRequest.getCar() != null) {
            user.setCar(userRequest.getCar());
        }
        userRepository.save(user);
       return userMapper.userToUserResponse(user);
    }

    public UserResponse findByIdUser(UUID id) {

        User user = userRepository
                .findById(id)
                .orElseThrow(() -> new UserNotFoundException("Пользователь с указанным " + id + " не найден"));
        return userMapper.userToUserResponse(user);
    }

    public List<User> findAllUsers() {

        return userRepository.findAll();
    }

    public void deleteUser(UUID id) {

        userRepository.deleteById(id);
    }
}
