package com.example.untitled.mapper;

import com.example.untitled.dto.AutoRequest;
import com.example.untitled.dto.AutoResponse;
import com.example.untitled.entity.Auto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AutoMapper {

     AutoResponse mapperAutoToAutoResponse(Auto auto);

     Auto mapperAutoRequestToAuto(AutoRequest AutoRequest);

     List<AutoResponse> mapperAutoListToAutoResponseList(List<Auto> autoList);

}
