package com.example.untitled.dto;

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
public class AutoPartRequest {
    @NotNull
    private UUID auto_id;
    @NotNull
    private String name;
    @NotNull
    private Integer price;
}
