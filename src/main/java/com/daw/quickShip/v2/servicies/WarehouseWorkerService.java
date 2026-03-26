package com.daw.quickShip.v2.servicies;

import com.daw.quickShip.v2.DTOs.PageResponse;
import com.daw.quickShip.v2.DTOs.RegisterWarehouseWorkerDTO;
import com.daw.quickShip.v2.entities.WarehouseWorker;
import org.springframework.data.domain.Pageable;

public interface WarehouseWorkerService {

    PageResponse<WarehouseWorker> listAll(Pageable pageable);
    WarehouseWorker findById(Long idWarehouseWorker);

    void save(RegisterWarehouseWorkerDTO dto);
    void changeActiveStatus(String idWarehouseWorker, boolean isActive);
}
