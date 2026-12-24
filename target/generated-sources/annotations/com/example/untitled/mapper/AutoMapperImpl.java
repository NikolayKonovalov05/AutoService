package com.example.untitled.mapper;

import com.example.untitled.dto.AutoRequest;
import com.example.untitled.dto.AutoResponse;
import com.example.untitled.dto.AutoUpdateResponse;
import com.example.untitled.entity.Auto;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-24T17:46:33+0300",
    comments = "version: 1.6.2, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class AutoMapperImpl implements AutoMapper {

    @Override
    public AutoResponse mapperAutoToAutoResponse(Auto auto) {
        if ( auto == null ) {
            return null;
        }

        AutoResponse autoResponse = new AutoResponse();

        autoResponse.setUser( auto.getUser() );
        autoResponse.setBrand( auto.getBrand() );
        autoResponse.setColor( auto.getColor() );
        autoResponse.setGosnumber( auto.getGosnumber() );

        return autoResponse;
    }

    @Override
    public Auto mapperAutoRequestToAuto(AutoRequest AutoRequest) {
        if ( AutoRequest == null ) {
            return null;
        }

        Auto auto = new Auto();

        auto.setBrand( AutoRequest.getBrand() );
        auto.setColor( AutoRequest.getColor() );
        auto.setGosnumber( AutoRequest.getGosnumber() );

        return auto;
    }

    @Override
    public AutoUpdateResponse mapperAutoUpdateRequest(Auto auto) {
        if ( auto == null ) {
            return null;
        }

        AutoUpdateResponse autoUpdateResponse = new AutoUpdateResponse();

        autoUpdateResponse.setBrand( auto.getBrand() );
        autoUpdateResponse.setColor( auto.getColor() );
        autoUpdateResponse.setGosnumber( auto.getGosnumber() );

        return autoUpdateResponse;
    }

    @Override
    public List<AutoResponse> mapperAutoListToAutoResponseList(List<Auto> autoList) {
        if ( autoList == null ) {
            return null;
        }

        List<AutoResponse> list = new ArrayList<AutoResponse>( autoList.size() );
        for ( Auto auto : autoList ) {
            list.add( mapperAutoToAutoResponse( auto ) );
        }

        return list;
    }
}
