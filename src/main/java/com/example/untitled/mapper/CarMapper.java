package com.example.untitled.mapper;

import com.example.untitled.dto.CarRequest;
import com.example.untitled.dto.CarResponse;
import com.example.untitled.entity.Car;

public interface CarMapper {

    public CarResponse mapperCarToCarResponse(Car car);

    public Car mapperCarRequestToCar (CarRequest CarRequest);


}
