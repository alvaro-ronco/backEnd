package com.daw.quickShip.v2.controllers;

import com.daw.quickShip.v2.DTOs.DeliveryDTO;
import com.daw.quickShip.v2.DTOs.PageResponse;
import com.daw.quickShip.v2.entities.Delivery;
import com.daw.quickShip.v2.servicies.DeliveryServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v2/delivery")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryServiceImpl deliveryService;

    @GetMapping
    public PageResponse<Delivery> listAll(Pageable pageable) {
        return deliveryService.listAll(pageable);
    }

    @GetMapping("/{id}")
    public Delivery findById(@PathVariable Long id) {
        return deliveryService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Void> save(@RequestBody DeliveryDTO pedidoDTO) {
        deliveryService.save(pedidoDTO);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/warehouseWorker/{warehouseWorkerId}")
    public ResponseEntity<Void> setWarehouseWorker(@PathVariable("id") Long deliveryId, @PathVariable("warehouseWorkerId") Long warehouseWorkerId) {
        deliveryService.setWarehouseWorker(deliveryId, warehouseWorkerId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/deliveryMan/{companyName}")
    public ResponseEntity<Void> setDeliveryMan(@PathVariable("id") Long deliveryId, @PathVariable String companyName) {
        deliveryService.setDeliveryMan(deliveryId, companyName);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> changeActiveStatus(@PathVariable("id") Long deliveryId, @RequestParam String status) {
        deliveryService.changeActiveStatus(deliveryId, status);
        return ResponseEntity.ok().build();
    }
}
