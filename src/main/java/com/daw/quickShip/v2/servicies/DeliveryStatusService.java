package com.daw.quickShip.v2.servicies;

import com.daw.quickShip.v2.entities.DeliveryStatus;

import java.util.List;

public interface DeliveryStatusService {

    List<DeliveryStatus> findAll();
    DeliveryStatus findByName(String status);

    void save(DeliveryStatus deliveryStatus);
}
