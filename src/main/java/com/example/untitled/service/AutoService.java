package com.example.untitled.service;

import com.example.untitled.dto.AutoRequest;
import com.example.untitled.dto.AutoResponse;
import com.example.untitled.dto.AutoUpdateResponse;
import com.example.untitled.entity.Auto;
import com.example.untitled.entity.User;
import com.example.untitled.exception.custom.AutoNotFoundException;
import com.example.untitled.exception.custom.UserNotFoundException;
import com.example.untitled.mapper.AutoMapper;
import com.example.untitled.repository.AutoRepository;
import com.example.untitled.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AutoService {

    private final AutoRepository autoRepository;
    private final AutoMapper autoMapper;
    private final UserRepository userRepository;

    @Transactional
    public AutoResponse createAuto(AutoRequest auto) {
        User user = userRepository
                .findById(auto.getUserId())
                .orElseThrow(() -> new UserNotFoundException("Пользователь с указанным " + auto.getUserId() + " не найден"));
        Auto newAuto = autoMapper.mapperAutoRequestToAuto(auto);
        newAuto.setUser(user);
        autoRepository.save(newAuto);
        return autoMapper.mapperAutoToAutoResponse(newAuto);

    }

    public AutoResponse getAuto(UUID id) {
        Auto auto = autoRepository
                .findById(id)
                .orElseThrow(() -> new AutoNotFoundException("Автомобиль с данным " + id + "не найден"));
        return autoMapper.mapperAutoToAutoResponse(auto);
    }

    public List<AutoResponse> getAutos() {
        List<Auto> list = autoRepository.findAll();
        return autoMapper.mapperAutoListToAutoResponseList(list);
    }

    public AutoUpdateResponse updateAuto(AutoRequest autoRequest, UUID id) {
        Auto auto = autoRepository
                .findById(id)
                .orElseThrow(() -> new AutoNotFoundException("Автомобиль с данным " + id + "не найден"));
        auto.setBrand(autoRequest.getBrand());
        auto.setColor(autoRequest.getColor());
        auto.setGosnumber(autoRequest.getGosnumber());
        Auto updateAuto = autoRepository.save(auto);
        return autoMapper.mapperAutoUpdateRequest(updateAuto);
    }

    public void deleteAuto(UUID id) {
        autoRepository.deleteById(id);
    }
}
