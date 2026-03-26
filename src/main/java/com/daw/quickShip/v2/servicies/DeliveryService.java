package com.daw.quickShip.v2.servicies;

import com.daw.quickShip.v2.DTOs.DeliveryDTO;
import com.daw.quickShip.v2.DTOs.PageResponse;
import com.daw.quickShip.v2.entities.Delivery;
import org.springframework.data.domain.Pageable;

public interface DeliveryService {

    PageResponse<Delivery> listAll(Pageable pageable);
    Delivery findById(Long idDelivery);

    void save(DeliveryDTO deliveryDTO);
    void setWarehouseWorker(Long idDelivery, Long idWarehouseWorker);
    void setDeliveryMan(Long idDelivery, String companyName);
    void changeActiveStatus(Long idDelivery, String status);
}
