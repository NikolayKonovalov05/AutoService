package com.example.untitled.mapper;

import com.example.untitled.dto.AutoPartRequest;
import com.example.untitled.dto.AutoPartResponse;
import com.example.untitled.entity.AutoPart;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-24T17:46:33+0300",
    comments = "version: 1.6.2, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class AutoPartMapperImpl implements AutoPartMapper {

    @Override
    public AutoPart autoPartRequestToAutoPart(AutoPartRequest autoPartRequest) {
        if ( autoPartRequest == null ) {
            return null;
        }

        AutoPart autoPart = new AutoPart();

        autoPart.setName( autoPartRequest.getName() );
        autoPart.setPrice( autoPartRequest.getPrice() );

        return autoPart;
    }

    @Override
    public AutoPartResponse autoPartResponse(Optional<AutoPart> autoPart) {
        if ( autoPart == null ) {
            return null;
        }

        AutoPartResponse autoPartResponse = new AutoPartResponse();

        return autoPartResponse;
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

    @Override
    public List<AutoPartResponse> listAutoPartResponse(List<AutoPart> autoPartList) {
        if ( autoPartList == null ) {
            return null;
        }

        List<AutoPartResponse> list = new ArrayList<AutoPartResponse>( autoPartList.size() );
        for ( AutoPart autoPart : autoPartList ) {
            list.add( autoPartResponse( autoPart ) );
        }

        return list;
    }
}
