package com.daw.quickShip.v2.servicies;

import com.daw.quickShip.v2.DTOs.PageResponse;
import com.daw.quickShip.v2.entities.AuditLog;
import com.daw.quickShip.v2.exceptions.FormatException;
import com.daw.quickShip.v2.repositories.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuditLogServiceImpl implements AuditLogService {

    private final AuditLogRepository auditLogRepository;

    @Override
    public PageResponse<AuditLog> searchLog(Pageable pageable) {
        Page<AuditLog> pageResponse =  auditLogRepository.findAll(pageable);
        return new PageResponse<>(
                pageResponse.getContent(),
                pageResponse.getNumber(),
                pageResponse.getSize(),
                pageResponse.getTotalElements(),
                pageResponse.getTotalPages()
        );
    }

    @Override
    @Transactional
    public void logAction(String username, String accion) {
        if (username == null || username.trim().isEmpty()) {
            throw new FormatException("Username cannot be null or blank");
        }
        if (accion == null || accion.trim().isEmpty()) {
            throw new FormatException("Accion cannot be null or blank");
        }

        AuditLog auditoria = AuditLog.builder()
                .username(username)
                .action(accion)
                .build();

        auditLogRepository.save(auditoria);
    }
}
