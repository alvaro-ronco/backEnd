package com.daw.quickShip.v2.controllers;

import com.daw.quickShip.v2.DTOs.PageResponse;
import com.daw.quickShip.v2.DTOs.RegisterWarehouseWorkerDTO;
import com.daw.quickShip.v2.entities.WarehouseWorker;
import com.daw.quickShip.v2.servicies.WarehouseWorkerServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v2/WarehouseWorker")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class WarehouseWorkerController {

    private final WarehouseWorkerServiceImpl warehouseWorkerService;

    @GetMapping
    public PageResponse<WarehouseWorker> listAll(Pageable pageable) {
        return warehouseWorkerService.listAll(pageable);
    }

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody RegisterWarehouseWorkerDTO dto) {
        warehouseWorkerService.save(dto);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{dni}")
    public ResponseEntity<Void> changeActiveStatus(@RequestParam String dniWarehouseWorker, @RequestParam boolean active) {
        warehouseWorkerService.changeActiveStatus(dniWarehouseWorker, active);
        return ResponseEntity.ok().build();
    }
}
