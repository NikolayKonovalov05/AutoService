package com.example.untitled.mapper;

import com.example.untitled.dto.AutoPartRequest;
import com.example.untitled.dto.AutoPartResponse;
import com.example.untitled.entity.AutoPart;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AutoPartMapper {

     AutoPart autoPartRequestToAutoPart (AutoPartRequest autoPartRequest);

     AutoPartResponse autoPartResponse (AutoPart autoPart);

     List<AutoPartResponse> listAutoPartResponse (List<AutoPart> autoPartList);


}
