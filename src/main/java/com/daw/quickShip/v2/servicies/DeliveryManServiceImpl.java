package com.daw.quickShip.v2.servicies;

import com.daw.quickShip.v2.DTOs.PageResponse;
import com.daw.quickShip.v2.DTOs.RegisterCredentialsDTO;
import com.daw.quickShip.v2.DTOs.RegisterDeliveryManDTO;
import com.daw.quickShip.v2.entities.DeliveryMan;
import com.daw.quickShip.v2.entities.security.Role;
import com.daw.quickShip.v2.exceptions.FormatException;
import com.daw.quickShip.v2.repositories.DeliveryManRepository;
import com.daw.quickShip.v2.repositories.RoleRepository;
import com.daw.quickShip.v2.utils.DeliveryManValidator;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class DeliveryManServiceImpl implements DeliveryManService {

    private final DeliveryManRepository deliveryManRepository;
    private final CredentialsServiceImpl credentialsService;
    private final AuditLogServiceImpl auditLogService;
    private final RoleRepository roleRepository;

    @Override
    public PageResponse<DeliveryMan> listAll(Pageable pageable) {
        Page<DeliveryMan> pageResponse = deliveryManRepository.findAll(pageable);
        return new PageResponse<>(
                pageResponse.getContent(),
                pageResponse.getNumber(),
                pageResponse.getSize(),
                pageResponse.getTotalElements(),
                pageResponse.getTotalPages()
        );
    }


    @Override
    public List<DeliveryMan> findByCompanyName(String companyName) {
        return deliveryManRepository.findByCompanyName(companyName);
    }

    @Override
    @Transactional
    public void save(RegisterDeliveryManDTO registerDeliveryManDTO) {
        // Validar campos
        DeliveryManValidator.validateDeliveryManData(registerDeliveryManDTO);

        // Comprobar si el DNI ya existe
        if (deliveryManRepository.existsByDni(registerDeliveryManDTO.dni())) {
            throw new FormatException("DNI already exists.");
        }

        // Comprobar si el email ya existe
        if (deliveryManRepository.existsByEmail(registerDeliveryManDTO.email())) {
            throw new FormatException("Email already exists.");
        }

        // Crear nuevo repartidor
        DeliveryMan deliveryMan = new DeliveryMan(registerDeliveryManDTO.companyName());

        deliveryMan.setName(registerDeliveryManDTO.name());
        deliveryMan.setDni(registerDeliveryManDTO.dni());
        deliveryMan.setEmail(registerDeliveryManDTO.email());
        deliveryMan.setPhoneNumber(registerDeliveryManDTO.phoneNumber());

        DeliveryMan savedDeliveryMan = deliveryManRepository.save(deliveryMan);

        Set<Role> deliveryManRoles = Set.of(
                roleRepository.findByName("ROLE_DELIVERY_MAN")
                        .orElseThrow(() -> new RuntimeException("Role not found"))
        );

        // Registrar credenciales
        credentialsService.register(
                new RegisterCredentialsDTO(
                        registerDeliveryManDTO.credentials_username(),
                        registerDeliveryManDTO.credentials_password(),
                        null,
                        deliveryManRoles
                )
        );

        auditLogService.logAction("admin", "Creado el repartidor con ID: " + savedDeliveryMan.getId());
    }

    @Override
    @Transactional
    public void changeActiveStatus(String dniRepartidor, boolean isActive) {
        DeliveryMan deliveryMan = deliveryManRepository.findByDni(dniRepartidor)
                .orElseThrow(() -> new EntityNotFoundException("Repartidor with DNI: " + dniRepartidor + " not found."));

        deliveryMan.setActive(isActive);
        deliveryManRepository.save(deliveryMan);
        auditLogService.logAction("admin", "Actualizado el estado del repartidor con ID: " + deliveryMan.getId());
    }
}


/*

    public void update(String dni, RegisterDeliveryManDTO registerDeliveryManDTO) {
        // Validar campos
        RepartidorValidator.validateRepartidorData(registerDeliveryManDTO);

        DeliveryMan existingDeliveryMan = deliveryManRepository.findByDni(dni)
                .orElseThrow(() -> new ResourceNotFoundException("Repartidor with DNI " + dni + " not found."));

        existingDeliveryMan.setNombre(registerDeliveryManDTO.name());
        existingDeliveryMan.setTelefono(registerDeliveryManDTO.phoneNumber());
        existingDeliveryMan.setEmail(registerDeliveryManDTO.email());
        existingDeliveryMan.setCompanyName(registerDeliveryManDTO.companyName());

        DeliveryMan updatedDeliveryMan = deliveryManRepository.save(existingDeliveryMan);
        auditLogService.logAction("admin", "Actualizado el repartidor con ID: " + updatedDeliveryMan.getId());
        return ResponseEntity.ok().build();
    }



 */