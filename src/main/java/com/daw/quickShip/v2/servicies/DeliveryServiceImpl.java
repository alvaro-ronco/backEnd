package com.daw.quickShip.v2.servicies;

import com.daw.quickShip.v2.DTOs.DeliveryDTO;
import com.daw.quickShip.v2.DTOs.PageResponse;
import com.daw.quickShip.v2.entities.Delivery;
import com.daw.quickShip.v2.entities.DeliveryMan;
import com.daw.quickShip.v2.entities.DeliveryStatus;
import com.daw.quickShip.v2.entities.WarehouseWorker;
import com.daw.quickShip.v2.exceptions.ResourceNotFoundException;
import com.daw.quickShip.v2.repositories.DeliveryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DeliveryServiceImpl implements DeliveryService {

    private final DeliveryRepository deliveryRepository;
    private final WarehouseWorkerServiceImpl warehouseWorkerService;
    private final DeliveryManServiceImpl deliveryManService;
    private final DeliveryStatusServiceImpl deliveryStatusService;
    private final ProductServiceImpl productService;
    private final AuditLogServiceImpl auditLogService;

    @Override
    public PageResponse<Delivery> listAll(Pageable pageable) {
        Page<Delivery> pageResponse = deliveryRepository.findAll(pageable);
        return new PageResponse<>(
                pageResponse.getContent(),
                pageResponse.getNumber(),
                pageResponse.getSize(),
                pageResponse.getTotalElements(),
                pageResponse.getTotalPages()
        );
    }

    @Override
    public Delivery findById(Long idDelivery) {
        return deliveryRepository.findById(idDelivery)
                .orElseThrow(() -> new ResourceNotFoundException("Delivery not found."));
    }

    @Override
    @Transactional
    public void save(DeliveryDTO deliveryDTO) {
        Delivery delivery = Delivery.builder()
                .address(deliveryDTO.address())
                .status(deliveryStatusService.findByName("NOT STARTED"))
                .product(productService.findById(deliveryDTO.idProduct()))
                .quantity(deliveryDTO.quantity())
                .build();

        delivery.setStatus(updateStatus(delivery).getStatus());
        Delivery newDelivery = deliveryRepository.save(delivery);
        auditLogService.logAction("admin", "Creado delivery con ID: " + newDelivery.getId());
    }

    @Override
    @Transactional
    public void setWarehouseWorker(Long idDelivery, Long idWarehouseWorker) {
        Delivery delivery = findById(idDelivery);
        WarehouseWorker warehouseWorker = warehouseWorkerService.findById(idWarehouseWorker);

        delivery.setWarehouseWorker(warehouseWorker);
        delivery.setStatus(updateStatus(delivery).getStatus());
        Delivery newDelivery = deliveryRepository.save(delivery);
        auditLogService.logAction("admin", "Asignado empleado con ID: " + warehouseWorker.getId() + " al delivery con ID: " + newDelivery.getId());
    }

    @Override
    @Transactional
    public void setDeliveryMan(Long idDelivery, String companyName) {
        Delivery delivery = findById(idDelivery);

        List<DeliveryMan> deliveryMEN = deliveryManService.findByCompanyName(companyName);
        if (deliveryMEN.isEmpty()) {
            throw new ResourceNotFoundException("Repartidores not found for: " + companyName);
        }

        DeliveryMan deliveryManConMenosDeliverys = deliveryMEN.stream()
                .min(Comparator.comparingInt(deliveryRepository::countByDeliveryMan))
                .orElseThrow(() -> new ResourceNotFoundException("Any repartidores found to assign."));

        delivery.setDeliveryMan(deliveryManConMenosDeliverys);
        delivery.setStatus(updateStatus(delivery).getStatus());
        Delivery newDelivery = deliveryRepository.save(delivery);
        auditLogService.logAction("admin", "Asignada empresa: " + companyName + " al delivery con ID: " + newDelivery.getId());
    }

    @Override
    @Transactional
    public void changeActiveStatus(Long idDelivery, String status) {
        Delivery delivery = findById(idDelivery);
        DeliveryStatus deliveryStatus = deliveryStatusService.findByName(status);

        delivery.setStatus(deliveryStatus);

        Delivery newDelivery = deliveryRepository.save(delivery);
        auditLogService.logAction("admin", "Cambiado el estado del delivery con ID: " + newDelivery.getId() + " a " + status);
    }

    private Delivery updateStatus(Delivery delivery) {
        String estado;

        if (delivery.getDeliveryMan() == null && delivery.getWarehouseWorker() == null) {
            estado = "NOT STARTED";
        } else if (delivery.getWarehouseWorker() == null) {
            estado = "EMPLOYEE NOT ASSIGNED";
        } else if (delivery.getDeliveryMan() == null) {
            estado = "SHIPPING COMPANY NOT ASSIGNED";
        } else {
            estado = "READY FOR DELIVERY";
        }
        delivery.setStatus(deliveryStatusService.findByName(estado));
        return delivery;
    }

}
