package com.daw.quickShip.v2.servicies;

import com.daw.quickShip.v2.DTOs.PageResponse;
import com.daw.quickShip.v2.DTOs.RegisterDeliveryManDTO;
import com.daw.quickShip.v2.entities.DeliveryMan;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface DeliveryManService {

    PageResponse<DeliveryMan> listAll(Pageable pageable);
    List<DeliveryMan> findByCompanyName(String CompanyName);

    void save(RegisterDeliveryManDTO registerDeliveryManDTO);
    void changeActiveStatus(String dniDeliveryMan, boolean isActive);
}
