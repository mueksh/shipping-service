package com.ecommerce.shipping_service.dto;

import com.ecommerce.shipping_service.model.ShipmentStatus;
import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShipmentDto {
    private String id;
    private Long orderId;
    private Long addressId;
    private ShipmentStatus status;
    private String trackingNumber;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
