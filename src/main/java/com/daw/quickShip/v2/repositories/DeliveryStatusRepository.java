package com.daw.quickShip.v2.repositories;

import com.daw.quickShip.v2.entities.DeliveryStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DeliveryStatusRepository extends JpaRepository<DeliveryStatus, Long> {

    Optional<DeliveryStatus> findByName(String name);
}
