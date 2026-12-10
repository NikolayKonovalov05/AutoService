package com.example.untitled.controller;

import com.example.untitled.dto.AutoRequest;
import com.example.untitled.dto.AutoResponse;
import com.example.untitled.dto.AutoUpdateResponse;
import com.example.untitled.service.AutoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auto")
@Slf4j
public class AutoController {

    private final AutoService autoService;

    @PostMapping("/auto")
    public ResponseEntity<AutoResponse> createAuto (@RequestBody AutoRequest autoRequest) {
        AutoResponse autoResponse = autoService.createAuto(autoRequest);
        log.info("Создан автомобиль: {}", autoResponse);
        return ResponseEntity.ok(autoResponse);
    }

    @GetMapping("/auto{id}")
    public ResponseEntity<AutoResponse> getAuto (@PathVariable UUID id) {
        AutoResponse autoResponse = autoService.getAuto(id);
        log.info("Найден автомобиль: {}",autoResponse);
        return ResponseEntity.ok(autoResponse);
    }

    @GetMapping("/autos")
    public ResponseEntity<List<AutoResponse>> getAllAutos () {
        List<AutoResponse> list = autoService.getAutos();
        log.info("Найдены автомобили: {}",list);
        return ResponseEntity.ok(list);
    }

    @PutMapping("/auto{id}")
    public ResponseEntity<AutoUpdateResponse> updateAuto (@RequestBody AutoRequest autoRequest,
                                                                   @PathVariable UUID id) {
        AutoUpdateResponse autoResponse = autoService.updateAuto(autoRequest,id);
        log.info("Изменены данные автомобиля с id = {}, {}",id,autoResponse);
        return ResponseEntity.ok(autoResponse);
    }

    @DeleteMapping("/auto{id}")
    public void deleteAuto (@PathVariable UUID id) {
        autoService.deleteAuto(id);
    }


}
