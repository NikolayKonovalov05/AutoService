package com.example.untitled.dto;

import com.example.untitled.entity.Auto;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AutoPartRequest {
    @NotNull
    private Auto auto;
    @NotNull
    private String name;
    @NotNull
    private Integer price;
}
