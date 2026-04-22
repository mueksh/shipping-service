package com.ecommerce.shipping_service.service;

import com.ecommerce.shipping_service.dto.CreateShipmentRequest;
import com.ecommerce.shipping_service.dto.ShipmentDto;
import com.ecommerce.shipping_service.dto.UpdateShipmentStatusRequest;

import java.util.List;

public interface ShipmentService {
    ShipmentDto createShipment(CreateShipmentRequest request);
    ShipmentDto getShipmentById(String id);
    ShipmentDto getShipmentByOrderId(Long orderId);
    ShipmentDto getShipmentByTrackingNumber(String trackingNumber);
    List<ShipmentDto> getAllShipments();
    ShipmentDto updateShipmentStatus(String id, UpdateShipmentStatusRequest request);
}
