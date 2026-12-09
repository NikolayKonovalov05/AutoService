package com.example.untitled.mapper;

import com.example.untitled.dto.AutoPartRequest;
import com.example.untitled.dto.AutoPartResponse;
import com.example.untitled.entity.AutoPart;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-09T19:03:06+0300",
    comments = "version: 1.6.2, compiler: javac, environment: Java 17.0.1 (Oracle Corporation)"
)
@Component
public class AutoPartMapperImpl implements AutoPartMapper {

    @Override
    public AutoPart autoPartRequestToAutoPart(AutoPartRequest autoPartRequest) {
        if ( autoPartRequest == null ) {
            return null;
        }

        AutoPart autoPart = new AutoPart();

        autoPart.setAuto( autoPartRequest.getAuto() );
        autoPart.setName( autoPartRequest.getName() );
        autoPart.setPrice( autoPartRequest.getPrice() );

        return autoPart;
    }

    @Override
    public AutoPartResponse autoPartResponse(AutoPart autoPart) {
        if ( autoPart == null ) {
            return null;
        }

        AutoPartResponse autoPartResponse = new AutoPartResponse();

        autoPartResponse.setAuto( autoPart.getAuto() );
        autoPartResponse.setName( autoPart.getName() );
        autoPartResponse.setPrice( autoPart.getPrice() );

        return autoPartResponse;
    }
}
