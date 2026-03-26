package com.daw.quickShip.v2.repositories;

import com.daw.quickShip.v2.DTOs.PageResponse;
import com.daw.quickShip.v2.entities.WarehouseWorker;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WarehouseWorkerRepository extends JpaRepository<WarehouseWorker, Long> {

    @Query("SELECT e FROM WarehouseWorker e WHERE e.isActive = :isActive")
    PageResponse<WarehouseWorker> findByIsActive(boolean isActive, Pageable pageable);
    Optional<WarehouseWorker> findByDni(String dni);

    boolean existsByDni(String dni);

    boolean existsByEmail(String email);

}
