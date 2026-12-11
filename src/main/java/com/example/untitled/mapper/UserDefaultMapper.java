package com.example.untitled.mapper;

import com.example.untitled.dto.UserRequest;
import com.example.untitled.dto.UserResponse;
import com.example.untitled.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserDefaultMapper {

    public User userRequestToUser (UserRequest userRequest) {

        User user = new User();
        user.setName(userRequest.getName());
        user.setSurname(userRequest.getSurname());
        user.setOtchestvo(userRequest.getOtchestvo());
        user.setAuto(userRequest.getAuto());
        user.setMobileNumber(userRequest.getMobileNumber());
        return user;
    }

    public UserResponse userToUserResponse (User user) {

        UserResponse userResponse = new UserResponse();
        userResponse.setName(user.getName());
        userResponse.setSurname(user.getSurname());
        userResponse.setAuto(user.getAuto());
        userResponse.setMobileNumber(user.getMobileNumber());
        return userResponse;
    }

    public List<UserResponse> userResponseList (List<User> userList) {
       return userList.stream().map(this::userToUserResponse).toList();
    }
}
