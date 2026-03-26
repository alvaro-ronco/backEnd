package com.daw.quickShip.v2.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Builder
@Entity
@Table(name = "Pedido")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String address;

    @ManyToOne
    @JoinColumn(name = "status_id")
    private DeliveryStatus status;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private int quantity;

    @ManyToOne
    @JoinColumn(name = "warehouseWorker_id")
    private WarehouseWorker warehouseWorker;

    @ManyToOne
    @JoinColumn(name = "deliveryMan_id")
    private DeliveryMan deliveryMan;

    private String deliveryCompany;

    private LocalDate creationDate;
    private LocalDate expectedDeliverDate;
    private LocalDate deliverDate;

    @PrePersist
    public void prePersist() {
        this.creationDate = LocalDate.now();
        this.expectedDeliverDate = LocalDate.now().plusDays(2);
    }
}
