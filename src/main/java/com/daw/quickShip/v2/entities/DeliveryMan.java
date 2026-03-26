package com.daw.quickShip.v2.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@AllArgsConstructor
public class DeliveryMan extends User{

    @NotEmpty
    private String companyName;
}
