package com.ecommerce.shipping_service.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateShipmentRequest {
    @NotNull(message = "Order ID is required")
    private Long orderId;

    @NotNull(message = "Address ID is required")
    private Long addressId;
}
