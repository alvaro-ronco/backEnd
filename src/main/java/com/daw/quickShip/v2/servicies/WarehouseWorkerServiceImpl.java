package com.daw.quickShip.v2.servicies;

import com.daw.quickShip.v2.DTOs.PageResponse;
import com.daw.quickShip.v2.DTOs.RegisterCredentialsDTO;
import com.daw.quickShip.v2.DTOs.RegisterWarehouseWorkerDTO;
import com.daw.quickShip.v2.entities.WarehouseWorker;
import com.daw.quickShip.v2.exceptions.FormatException;
import com.daw.quickShip.v2.exceptions.ResourceNotFoundException;
import com.daw.quickShip.v2.repositories.WarehouseWorkerRepository;
import com.daw.quickShip.v2.utils.WarehouseWorkerValidator;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class WarehouseWorkerServiceImpl implements WarehouseWorkerService {

    private final AuditLogServiceImpl auditLogService;
    private final WarehouseWorkerRepository warehouseWorkerRepository;
    private final CredentialsServiceImpl credentialsService;

    @Override
    public PageResponse<WarehouseWorker> listAll(Pageable pageable) {
        Page<WarehouseWorker> pageResponse = warehouseWorkerRepository.findAll(pageable);
        return new PageResponse<>(
                pageResponse.getContent(),
                pageResponse.getNumber(),
                pageResponse.getSize(),
                pageResponse.getTotalElements(),
                pageResponse.getTotalPages()
        );
    }

    @Override
    public WarehouseWorker findById(Long idWarehouseWorker) {
        return warehouseWorkerRepository.findById(idWarehouseWorker)
                .orElseThrow(() -> new ResourceNotFoundException("WarehouseWorker not found"));
    }

    @Override
    @Transactional
    public void save(RegisterWarehouseWorkerDTO registerWarehouseWorkerDTO) {

        // Validar campos
        WarehouseWorkerValidator.validateWarehouseWorkerData(registerWarehouseWorkerDTO);

        // Comprobar si el DNI ya existe
        if (warehouseWorkerRepository.existsByDni(registerWarehouseWorkerDTO.dni())) {
            throw new FormatException("DNI already exists.");
        }

        // Comprobar si el email ya existe
        if (warehouseWorkerRepository.existsByEmail(registerWarehouseWorkerDTO.email())) {
            throw new FormatException("email already exists.");
        }

        // Crear nuevo empleado
        WarehouseWorker warehouseWorker = new WarehouseWorker();
        warehouseWorker.setName(registerWarehouseWorkerDTO.nombre());
        warehouseWorker.setDni(registerWarehouseWorkerDTO.dni());
        warehouseWorker.setEmail(registerWarehouseWorkerDTO.email());
        warehouseWorker.setPhoneNumber(registerWarehouseWorkerDTO.telefono());

        WarehouseWorker savedWarehouseWorker = warehouseWorkerRepository.save(warehouseWorker);

        // Registrar credenciales
        credentialsService.register(
                new RegisterCredentialsDTO(
                        registerWarehouseWorkerDTO.username(),
                        registerWarehouseWorkerDTO.password(),
                        savedWarehouseWorker,
                        null
                )
        );
        auditLogService.logAction("admin", "Creado nuevo empleado con ID: " + warehouseWorker.getId());
    }

    @Override
    @Transactional
    public void changeActiveStatus(String dniWarehouseWorker, boolean isActive) {
        WarehouseWorker warehouseWorker = warehouseWorkerRepository.findByDni(dniWarehouseWorker)
                .orElseThrow(() -> new EntityNotFoundException("WarehouseWorker not found with DNI: " + dniWarehouseWorker));

        warehouseWorker.setActive(isActive);
        warehouseWorkerRepository.save(warehouseWorker);

        String action = isActive ? "Activado empleado con ID: " + warehouseWorker.getId() : "Desactivado empleado con ID: " + warehouseWorker.getDni();
        auditLogService.logAction("admin", action);
    }

}

/*

    @Override
    @Transactional
    public void update(String dni, RegisterWarehouseWorkerDTO registerWarehouseWorkerDTO) {

        // Validar campos
        WarehouseWorkerValidator.validateWarehouseWorkerData(registerWarehouseWorkerDTO);

        WarehouseWorker existingWarehouseWorker = empleadoRepository.findByDni(dni)
                .orElseThrow(() -> new ResourceNotFoundException("WarehouseWorker with DNI " + dni + " not found."));

        // Actualizar campos permitidos
        existingWarehouseWorker.setNombre(registerWarehouseWorkerDTO.nombre());
        existingWarehouseWorker.setTelefono(registerWarehouseWorkerDTO.telefono());
        existingWarehouseWorker.setEmail(registerWarehouseWorkerDTO.email());

        empleadoRepository.save(existingWarehouseWorker);

        auditoriaService.realizarAnotacion("admin", "Actualizado empleado con ID: " + existingWarehouseWorker.getId());
        return ResponseEntity.ok().build();
    }
 */