package com.daw.quickShip.v2.controllers;

import com.daw.quickShip.v2.DTOs.PageResponse;
import com.daw.quickShip.v2.DTOs.RegisterDeliveryManDTO;
import com.daw.quickShip.v2.entities.DeliveryMan;
import com.daw.quickShip.v2.servicies.DeliveryManService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v2/deliveryMan")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class DeliveryManController {

    private final DeliveryManService deliveryManService;

    @GetMapping
    public PageResponse<DeliveryMan> listAll(Pageable pageable) {
        return deliveryManService.listAll(pageable);
    }

    @PostMapping
    public ResponseEntity<Void> save(@RequestBody RegisterDeliveryManDTO registerDeliveryManDTO) {
        deliveryManService.save(registerDeliveryManDTO);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/status")
    public ResponseEntity<Void> changeActiveStatus(@RequestParam String dni, @RequestParam boolean active) {
        deliveryManService.changeActiveStatus(dni, active);
        return ResponseEntity.ok().build();
    }
}