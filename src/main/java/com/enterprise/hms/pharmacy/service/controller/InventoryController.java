package com.enterprise.hms.pharmacy.service.controller;

import com.enterprise.hms.pharmacy.service.dto.InventoryDto;
import com.enterprise.hms.pharmacy.service.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/inventorys")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService service;

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody InventoryDto request) {
        // Stub: convert DTO to Entity and call service
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Void> getAll() {
        // Stub: call service and return mapped DTOs
        return ResponseEntity.ok().build();
    }
}
