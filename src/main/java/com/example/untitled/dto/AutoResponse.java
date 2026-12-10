package com.example.untitled.dto;

import com.example.untitled.entity.User;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class AutoResponse {

    private User user;
    private String brand;
    private String color;
    private String gosnumber;
}
