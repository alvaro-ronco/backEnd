package com.daw.quickShip.v2.controllers;

import com.daw.quickShip.v2.DTOs.AuditLogDTO;
import com.daw.quickShip.v2.DTOs.PageResponse;
import com.daw.quickShip.v2.entities.AuditLog;
import com.daw.quickShip.v2.servicies.AuditLogServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v2/auditLog")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class AuditLogController {

    private final AuditLogServiceImpl auditLogService;

    @GetMapping
    public PageResponse<AuditLog> searchLog(Pageable pageable) {
        return auditLogService.searchLog(pageable);
    }

    @PostMapping
    public ResponseEntity<Void> logAction(@Valid @RequestBody AuditLogDTO request) {
        auditLogService.logAction(request.username(), request.action());
        return ResponseEntity.ok().build();
    }
}
