package com.daw.quickShip.v2.DTOs;

public record DeliveryDTO(
        int id,
        String address,
        String status,
        Long idProduct,
        int quantity,
        Long idWarehouseWorker,
        String companyName
        ) {
}
