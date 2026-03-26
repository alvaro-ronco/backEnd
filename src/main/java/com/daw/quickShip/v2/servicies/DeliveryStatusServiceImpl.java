package com.daw.quickShip.v2.servicies;

import com.daw.quickShip.v2.entities.DeliveryStatus;
import com.daw.quickShip.v2.exceptions.ResourceNotFoundException;
import com.daw.quickShip.v2.repositories.DeliveryStatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DeliveryStatusServiceImpl implements DeliveryStatusService {

    private final DeliveryStatusRepository deliveryStatusRepository;

    @Override
    public List<DeliveryStatus> findAll() {
        return deliveryStatusRepository.findAll();
    }

    @Override
    public DeliveryStatus findByName(String status) {
        return deliveryStatusRepository.findByName(status.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Estado not valid."));
    }

    @Override
    public void save(DeliveryStatus deliveryStatus) {
        deliveryStatusRepository.save(deliveryStatus);
    }
}
