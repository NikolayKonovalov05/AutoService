package com.example.untitled.controller;

import com.example.untitled.dto.AutoPartRequest;
import com.example.untitled.dto.AutoPartResponse;
import com.example.untitled.service.AutoPartService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/autoparts")
@Slf4j
public class AutoPartController {

    private final AutoPartService autoPartService;

    @PostMapping("/autopart")
    public ResponseEntity<AutoPartResponse> createAutoPart(@RequestBody AutoPartRequest autoPartRequest) {
        log.info("Создана автозапчасть: {}", autoPartRequest);
        return ResponseEntity.ok(autoPartService.createAutoPart(autoPartRequest));
    }

    @GetMapping("/autopart{id}")
    public ResponseEntity<AutoPartResponse> getAutoPart(@PathVariable UUID id) {
        AutoPartResponse autoPartResponse = autoPartService.getAutoPart(id);
        log.info("Получена автозапчасть: {}", autoPartResponse);
        return ResponseEntity.ok(autoPartResponse);

    }

    @GetMapping("/autoparts")
    public ResponseEntity<List<AutoPartResponse>> getAllAutoParts() {
        List<AutoPartResponse> autoPartResponse = autoPartService.getAllAutoPart();
        log.info("Получены автозапчасти: {}", autoPartResponse);
        return ResponseEntity.ok(autoPartResponse);
    }

    @PutMapping("/autoparts{id}")
    public ResponseEntity<AutoPartResponse> updateAutoPart(@RequestBody AutoPartRequest autoPartRequest,
                                                           @PathVariable UUID id) {
        AutoPartResponse autoPartResponse = autoPartService.updateAutoPart(autoPartRequest, id);
        log.info("Изменена автозапчасть: {}", autoPartResponse);
        return ResponseEntity.ok(autoPartResponse);
    }

    @GetMapping("/orderautopart")
    public ResponseEntity<AutoPartResponse> orderByeAutoPart(@RequestParam String name,
                                                             @RequestParam String brand) {
        AutoPartResponse autoPartResponse = autoPartService.orderByeAutoPart(name, brand);
        log.info("Оформлен заказ на покупку автозапчасти: {}", autoPartResponse);
        return ResponseEntity.ok(autoPartResponse);
    }

    @DeleteMapping("/autopart{id}")
    public void deleteAutoPart(@PathVariable UUID id) {
        autoPartService.deleteAutoPart(id);
        log.info("Удалена автозапчасть: {}", id);
    }
}
