package com.example.untitled.service;

import com.example.untitled.dto.UserMobNumberResponse;
import com.example.untitled.dto.UserRequest;
import com.example.untitled.dto.UserResponse;
import com.example.untitled.entity.User;
import com.example.untitled.exception.custom.UserNotFoundException;
import com.example.untitled.mapper.UserDefaultMapper;
import com.example.untitled.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserDefaultMapper userMapper;

    public UserService(UserRepository userRepository, UserDefaultMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserResponse saveHuman(UserRequest userRequest) {
        User user = userMapper.userRequestToUser(userRequest);
        User saveuser = userRepository.save(user);
        return userMapper.userToUserResponse(saveuser);
    }

    public UserResponse updateHuman(UserRequest userRequest, UUID id) {
        User user = userRepository
                .findById(id)
                .orElseThrow(() -> new UserNotFoundException("Пользователь с указанным " + id + " не найден"));
        if (userRequest.getName() != null) {
            user.setName(userRequest.getName());
        }
        if (userRequest.getSurname() != null) {
            user.setSurname(userRequest.getSurname());
        }
        if (userRequest.getOtchestvo() != null) {
            user.setOtchestvo(userRequest.getOtchestvo());
        }
        if (userRequest.getAuto() != null) {
            user.setAuto(userRequest.getAuto());
        }
        if (userRequest.getMobileNumber() != null) {
            user.setMobileNumber(userRequest.getMobileNumber());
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

    public List<UserResponse> findAllUsers() {

        List<User> userList = userRepository.findAll();
        return userMapper.userResponseList(userList);
    }

    public UserMobNumberResponse findByIdUserMobNumber(UUID id) {

        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("Пользователь с указанным " + id + " не найден"));
        UserMobNumberResponse userMobNumberResponse = new UserMobNumberResponse();
        userMobNumberResponse.setUserId(user.getId());
        userMobNumberResponse.setName(user.getName());
        userMobNumberResponse.setMobileNumber(user.getMobileNumber());
        return userMobNumberResponse;
    }

    public void deleteUser(UUID id) {

        userRepository.deleteById(id);
    }
}
