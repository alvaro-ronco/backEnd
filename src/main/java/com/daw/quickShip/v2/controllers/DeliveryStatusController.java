package com.daw.quickShip.v2.controllers;

import com.daw.quickShip.v2.entities.DeliveryStatus;
import com.daw.quickShip.v2.servicies.DeliveryStatusServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2/estadoPedido")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class DeliveryStatusController {

    private final DeliveryStatusServiceImpl deliveryStatusService;

    @GetMapping
    public List<DeliveryStatus> findAll(){
        return deliveryStatusService.findAll();
    }

    @PostMapping
    public void save(@RequestBody DeliveryStatus deliveryStatus) {
        deliveryStatusService.save(deliveryStatus);
    }
}
