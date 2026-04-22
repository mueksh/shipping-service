package com.ecommerce.shipping_service.controller;

import com.ecommerce.shipping_service.dto.CreateShipmentRequest;
import com.ecommerce.shipping_service.dto.ShipmentDto;
import com.ecommerce.shipping_service.dto.UpdateShipmentStatusRequest;
import com.ecommerce.shipping_service.service.ShipmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/shipments")
@RequiredArgsConstructor
public class ShipmentController {

    private final ShipmentService shipmentService;

    @PostMapping
    public ResponseEntity<ShipmentDto> createShipment(@Valid @RequestBody CreateShipmentRequest request) {
        log.info("REST request to create shipment for order: {}", request.getOrderId());
        ShipmentDto shipmentDto = shipmentService.createShipment(request);
        return new ResponseEntity<>(shipmentDto, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShipmentDto> getShipmentById(@PathVariable String id) {
        log.info("REST request to get shipment by id: {}", id);
        return ResponseEntity.ok(shipmentService.getShipmentById(id));
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<ShipmentDto> getShipmentByOrderId(@PathVariable Long orderId) {
        log.info("REST request to get shipment by orderId: {}", orderId);
        return ResponseEntity.ok(shipmentService.getShipmentByOrderId(orderId));
    }

    @GetMapping("/tracking/{trackingNumber}")
    public ResponseEntity<ShipmentDto> getShipmentByTrackingNumber(@PathVariable String trackingNumber) {
        log.info("REST request to get shipment by trackingNumber: {}", trackingNumber);
        return ResponseEntity.ok(shipmentService.getShipmentByTrackingNumber(trackingNumber));
    }

    @GetMapping
    public ResponseEntity<List<ShipmentDto>> getAllShipments() {
        log.info("REST request to get all shipments");
        return ResponseEntity.ok(shipmentService.getAllShipments());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ShipmentDto> updateShipmentStatus(
            @PathVariable String id,
            @Valid @RequestBody UpdateShipmentStatusRequest request) {
        log.info("REST request to update shipment status for id: {} to {}", id, request.getStatus());
        return ResponseEntity.ok(shipmentService.updateShipmentStatus(id, request));
    }
}
