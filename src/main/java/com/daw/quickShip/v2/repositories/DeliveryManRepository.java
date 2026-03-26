package com.daw.quickShip.v2.repositories;

import com.daw.quickShip.v2.entities.DeliveryMan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeliveryManRepository extends JpaRepository<DeliveryMan, Long> {

    @Query("SELECT DISTINCT d.companyName FROM DeliveryMan d WHERE d.companyName IS NOT NULL AND d.isActive = true")
    List<String> findDistinctCompanyName();

    List<DeliveryMan> findByCompanyName(String companyName);
    Optional<DeliveryMan> findByDni(String dni);

    boolean existsByDni(String dni);
    boolean existsByEmail(String email);
}