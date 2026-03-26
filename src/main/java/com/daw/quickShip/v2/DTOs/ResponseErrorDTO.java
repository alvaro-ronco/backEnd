package com.daw.quickShip.v2.DTOs;

public record ResponseErrorDTO(
        String code,
        String message,
        Object details
) {
}
