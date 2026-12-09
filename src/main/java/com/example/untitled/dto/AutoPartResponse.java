package com.example.untitled.dto;

import com.example.untitled.entity.Auto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AutoPartResponse {

    private Auto auto;
    private String name;
    private Integer price;
}
