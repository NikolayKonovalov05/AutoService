package com.example.untitled.dto;

import com.example.untitled.entity.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AutoResponse {

    private User user;
    private String brand;
    private String color;
    private String gosnumber;
}
