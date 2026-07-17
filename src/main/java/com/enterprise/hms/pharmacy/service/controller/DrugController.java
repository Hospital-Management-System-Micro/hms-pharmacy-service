package com.enterprise.hms.pharmacy.service.controller;

import com.enterprise.hms.pharmacy.service.dto.DrugDto;
import com.enterprise.hms.pharmacy.service.service.DrugService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/drugs")
@RequiredArgsConstructor
public class DrugController {

    private final DrugService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'SYSTEM')")
    public ResponseEntity<Void> create(@Valid @RequestBody DrugDto request) {
        // Logic implemented here
        return ResponseEntity.ok().build();
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('SCOPE_read')")
    public ResponseEntity<Void> getAll() {
        return ResponseEntity.ok().build();
    }
}
