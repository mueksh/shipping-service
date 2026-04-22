package com.ecommerce.shipping_service.mapper;

import com.ecommerce.shipping_service.dto.CreateShipmentRequest;
import com.ecommerce.shipping_service.dto.ShipmentDto;
import com.ecommerce.shipping_service.model.Shipment;
import com.ecommerce.shipping_service.model.ShipmentStatus;
import org.springframework.stereotype.Component;

@Component
public class ShipmentMapper {

    public Shipment toEntity(CreateShipmentRequest request) {
        if (request == null) {
            return null;
        }
        return Shipment.builder()
                .orderId(request.getOrderId())
                .addressId(request.getAddressId())
                .status(ShipmentStatus.PENDING)
                .build();
    }

    public ShipmentDto toDto(Shipment shipment) {
        if (shipment == null) {
            return null;
        }
        return ShipmentDto.builder()
                .id(shipment.getId())
                .orderId(shipment.getOrderId())
                .addressId(shipment.getAddressId())
                .status(shipment.getStatus())
                .trackingNumber(shipment.getTrackingNumber())
                .createdAt(shipment.getCreatedAt())
                .updatedAt(shipment.getUpdatedAt())
                .build();
    }
}
