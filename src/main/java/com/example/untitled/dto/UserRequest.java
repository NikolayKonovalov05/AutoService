package com.example.untitled.dto;


import com.example.untitled.entity.Auto;
import com.example.untitled.validator.BLRMobileNumber;
import jakarta.validation.constraints.NotNull;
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
    @BLRMobileNumber
    private String mobileNumber;
    private List<Auto> auto;
}
