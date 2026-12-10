package com.example.untitled.dto;

import com.example.untitled.entity.User;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AutoRequest {
    @NotNull
    private UUID userId;
    @NotNull
    private String brand;
    @NotNull
    private String color;
    @NotNull
    private String gosnumber;

}
