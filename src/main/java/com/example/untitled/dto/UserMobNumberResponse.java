package com.example.untitled.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserMobNumberResponse {

    private UUID userId;
    private String name;
    private String mobileNumber;

    @Override
    public String toString() {
        return "UserMobNumberRequest{" +
                "userId=" + userId +
                ", name='" + name + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                '}';
    }
}
