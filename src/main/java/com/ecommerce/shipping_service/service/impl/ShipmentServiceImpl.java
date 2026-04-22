package com.ecommerce.shipping_service.service.impl;

import com.ecommerce.shipping_service.dto.CreateShipmentRequest;
import com.ecommerce.shipping_service.dto.ShipmentDto;
import com.ecommerce.shipping_service.dto.UpdateShipmentStatusRequest;
import com.ecommerce.shipping_service.exception.ResourceNotFoundException;
import com.ecommerce.shipping_service.mapper.ShipmentMapper;
import com.ecommerce.shipping_service.model.Shipment;
import com.ecommerce.shipping_service.model.ShipmentStatus;
import com.ecommerce.shipping_service.repository.ShipmentRepository;
import com.ecommerce.shipping_service.service.ShipmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ShipmentServiceImpl implements ShipmentService {

    private final ShipmentRepository shipmentRepository;
    private final ShipmentMapper shipmentMapper;

    @Override
    public ShipmentDto createShipment(CreateShipmentRequest request) {
        log.info("Creating new shipment for orderId: {}", request.getOrderId());
        
        // Check if shipment already exists for this order
        shipmentRepository.findByOrderId(request.getOrderId()).ifPresent(s -> {
            throw new IllegalArgumentException("Shipment already exists for order ID: " + request.getOrderId());
        });

        Shipment shipment = shipmentMapper.toEntity(request);
        Shipment savedShipment = shipmentRepository.save(shipment);
        
        log.info("Shipment created successfully with id: {}", savedShipment.getId());
        return shipmentMapper.toDto(savedShipment);
    }

    @Override
    public ShipmentDto getShipmentById(String id) {
        log.info("Fetching shipment by id: {}", id);
        Shipment shipment = shipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shipment not found with id: " + id));
        return shipmentMapper.toDto(shipment);
    }

    @Override
    public ShipmentDto getShipmentByOrderId(Long orderId) {
        log.info("Fetching shipment by orderId: {}", orderId);
        Shipment shipment = shipmentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Shipment not found for order id: " + orderId));
        return shipmentMapper.toDto(shipment);
    }

    @Override
    public ShipmentDto getShipmentByTrackingNumber(String trackingNumber) {
        log.info("Fetching shipment by trackingNumber: {}", trackingNumber);
        Shipment shipment = shipmentRepository.findByTrackingNumber(trackingNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Shipment not found with tracking number: " + trackingNumber));
        return shipmentMapper.toDto(shipment);
    }

    @Override
    public List<ShipmentDto> getAllShipments() {
        log.info("Fetching all shipments");
        return shipmentRepository.findAll().stream()
                .map(shipmentMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ShipmentDto updateShipmentStatus(String id, UpdateShipmentStatusRequest request) {
        log.info("Updating shipment status for id: {} to {}", id, request.getStatus());
        Shipment shipment = shipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shipment not found with id: " + id));
        
        shipment.setStatus(request.getStatus());
        
        // Generate tracking number when shipped, if not already generated
        if (request.getStatus() == ShipmentStatus.SHIPPED && shipment.getTrackingNumber() == null) {
            String trackingNumber = "TRK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            shipment.setTrackingNumber(trackingNumber);
            log.info("Generated tracking number {} for shipment id: {}", trackingNumber, id);
        }
        
        Shipment updatedShipment = shipmentRepository.save(shipment);
        return shipmentMapper.toDto(updatedShipment);
    }
}
