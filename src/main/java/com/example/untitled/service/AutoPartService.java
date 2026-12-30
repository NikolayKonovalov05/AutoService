package com.example.untitled.service;


import com.example.untitled.dto.AutoPartRequest;
import com.example.untitled.dto.AutoPartResponse;
import com.example.untitled.entity.Auto;
import com.example.untitled.entity.AutoPart;
import com.example.untitled.exception.custom.AutoNotFoundException;
import com.example.untitled.exception.custom.AutoPartNotFoundException;
import com.example.untitled.kafka.KafkaService;
import com.example.untitled.mapper.AutoPartMapper;
import com.example.untitled.repository.AutoPartRepository;
import com.example.untitled.repository.AutoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor

public class AutoPartService {

    private final AutoPartRepository autoPartRepository;
    private final AutoPartMapper autoPartMapper;
    private final AutoRepository autoRepository;
    private final KafkaService kafkaService;

    @Transactional
    public AutoPartResponse createAutoPart(AutoPartRequest autoPartRequest) {

        AutoPart autoPart = autoPartMapper.autoPartRequestToAutoPart(autoPartRequest);
        Auto auto = autoRepository
                .findById(autoPartRequest.getAuto_id())
                .orElseThrow(() -> new AutoNotFoundException("Автомобиль с данным " + autoPartRequest.getAuto_id() + "не найден"));
        autoPart.setAuto(auto);
        autoPartRepository.save(autoPart);
        return autoPartMapper.autoPartResponse(autoPart);
    }

    public AutoPartResponse getAutoPart(UUID id) {
        AutoPart autoPart = autoPartRepository
                .findById(id)
                .orElseThrow(() -> new AutoPartNotFoundException("Автозапчасть с указанными id " + id + "не найдена"));
        return autoPartMapper.autoPartResponse(autoPart);
    }

    public List<AutoPartResponse> getAllAutoPart() {
        List<AutoPart> autoPartList = autoPartRepository.findAll();
        return autoPartMapper.listAutoPartResponse(autoPartList);
    }

    @Transactional
    public AutoPartResponse updateAutoPart(AutoPartRequest autoPartRequest, UUID id) {
        AutoPart autoPart = autoPartRepository
                .findById(id)
                .orElseThrow(() -> new AutoPartNotFoundException("Автозапчасть с указанными id " + id + "не найдена"));
        Auto auto = autoRepository
                .findById(autoPartRequest.getAuto_id())
                .orElseThrow(() -> new AutoNotFoundException("Автомобиль с данным " + autoPartRequest.getAuto_id() + "не найден"));
        autoPart.setAuto(auto);
        autoPart.setName(autoPartRequest.getName());
        autoPart.setPrice(autoPartRequest.getPrice());
        return autoPartMapper.autoPartResponse(autoPart);
    }

    public AutoPartResponse orderByeAutoPart(String name, String brand) {
        Optional<AutoPart> autoPart = autoPartRepository.findByNameAutoPart(name, brand);
        AutoPartResponse autoPartResponse = autoPartMapper.autoPartResponse(autoPart);
        kafkaService.send("1", autoPartResponse);
        return autoPartResponse;
    }

    public void deleteAutoPart(UUID id) {
        autoRepository.deleteById(id);
    }
}
