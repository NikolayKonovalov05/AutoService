package com.example.untitled.dto;


import com.example.untitled.entity.Car;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserRequest {

    @NotNull
    private String name;
    @NotNull
    private String surname;
    @NotNull
    private String otchestvo;
    private List<Car> car;
}
