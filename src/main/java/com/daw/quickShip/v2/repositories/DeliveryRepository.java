package com.daw.quickShip.v2.repositories;

import com.daw.quickShip.v2.entities.Delivery;
import com.daw.quickShip.v2.entities.DeliveryMan;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeliveryRepository extends JpaRepository<Delivery, Long> {

    List<Delivery> findByDeliveryMan_CompanyName(@NotNull String companyName);
    int countByDeliveryMan(DeliveryMan deliveryMan);
}
