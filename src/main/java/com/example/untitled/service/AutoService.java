package com.example.untitled.service;

import com.example.untitled.dto.AutoRequest;
import com.example.untitled.dto.AutoResponse;
import com.example.untitled.entity.Auto;
import com.example.untitled.exception.custom.AutoNotFoundException;
import com.example.untitled.mapper.AutoMapper;
import com.example.untitled.repository.AutoPartRepository;
import com.example.untitled.repository.AutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AutoService {

    private final AutoRepository autoRepository;
    private final AutoMapper autoMapper;

    private final AutoPartRepository autoPartRepository;

    public AutoResponse createAuto(AutoRequest auto) {

        Auto newAuto = autoMapper.mapperAutoRequestToAuto(auto);
        autoRepository.save(newAuto);
        return autoMapper.mapperAutoToAutoResponse(newAuto);

    }

    public AutoResponse getAuto (UUID id) {
        Auto auto = autoRepository
                .findById(id)
                .orElseThrow(() -> new AutoNotFoundException("Автомобиль с данным " + id + "не найден"));
        return autoMapper.mapperAutoToAutoResponse(auto);
    }

    public List<AutoResponse> getAutos () {
        List<Auto> list = autoRepository.findAll();
       return autoMapper.mapperAutoListToAutoResponseList(list);
    }

    public AutoResponse updateAuto (AutoRequest autoRequest, UUID id) {
        Auto auto = autoRepository
                .findById(id)
                .orElseThrow(() -> new AutoNotFoundException("Автомобиль с данным " + id + "не найден"));
        auto.setUser(autoRequest.getUser());
        auto.setBrand(autoRequest.getBrand());
        auto.setColor(autoRequest.getColor());
        auto.setGosnumber(autoRequest.getGosnumber());
        Auto updateAuto = autoRepository.save(auto);
        return autoMapper.mapperAutoToAutoResponse(updateAuto);
    }

    public void deleteAuto (UUID id) {
        autoRepository.deleteById(id);
    }
}
