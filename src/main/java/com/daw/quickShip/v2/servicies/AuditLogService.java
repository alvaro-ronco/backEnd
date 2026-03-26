package com.daw.quickShip.v2.servicies;

import com.daw.quickShip.v2.DTOs.PageResponse;
import com.daw.quickShip.v2.entities.AuditLog;
import org.springframework.data.domain.Pageable;

public interface AuditLogService {

    PageResponse<AuditLog> searchLog(Pageable pageable);
    void logAction(String username, String action);
}