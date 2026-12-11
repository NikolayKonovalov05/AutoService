package com.example.untitled.dto;

import com.example.untitled.entity.Auto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {

    private String name;
    private String surname;
    private String mobileNumber;
    private List<Auto> auto;

    @Override
    public String toString() {
        return "UserResponse{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", auto=" + auto +
                '}';
    }
}
