package com.daw.quickShip.v2.utils;

import com.daw.quickShip.v2.DTOs.RegisterDeliveryManDTO;
import com.daw.quickShip.v2.entities.DeliveryMan;
import com.daw.quickShip.v2.exceptions.FormatException;

public class DeliveryManValidator {

    /**
     * Validates the {@link RegisterDeliveryManDTO} and thrown a {@link FormatException} if anything is incorrect
     * @param dto the {@link DeliveryMan} to check
     */
    public static void validateDeliveryManData(RegisterDeliveryManDTO dto) {
        if (dto.name() == null || dto.name().isBlank()) {
            throw new FormatException("El nombre no puede estar vacío.");
        }

        if (dto.dni() == null || !dto.dni().matches("\\d{8}[A-HJ-NP-TV-Z]")) {
            throw new FormatException("El DNI tiene un formato inválido.");
        }

        if (dto.email() == null || !dto.email().matches("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            throw new FormatException("El email tiene un formato inválido.");
        }

        if (dto.phoneNumber() == null || !dto.phoneNumber().matches("\\d{9}")) {
            throw new FormatException("El teléfono tiene un formato inválido.");
        }
    }
}
