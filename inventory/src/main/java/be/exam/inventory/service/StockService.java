package be.exam.inventory.service;

import be.exam.inventory.dto.*;
import be.exam.inventory.entity.Product;
import be.exam.inventory.entity.StockMovement;
import be.exam.inventory.entity.Warehouse;
import be.exam.inventory.entity.enums.StockMovementType;
import be.exam.inventory.exception.StockException;
import be.exam.inventory.repository.StockMovementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class StockService {

    private final StockMovementRepository stockMovementRepository;
    private final ProductService productService;
    private final WarehouseService warehouseService;

    public StockMovementResponse stockIn(StockInRequest request) {
        Product product = productService.getById(request.productId());
        Warehouse warehouse = warehouseService.getById(request.warehouseId());

        StockMovement movement = StockMovement.builder()
                .type(StockMovementType.IN)
                .product(product)
                .toWarehouse(warehouse)
                .quantity(request.quantity())
                .createdAt(LocalDateTime.now())
                .build();

        return mapToResponse(stockMovementRepository.save(movement));
    }

    public StockMovementResponse stockOut(StockOutRequest request) {
        Product product = productService.getById(request.productId());
        Warehouse warehouse = warehouseService.getById(request.warehouseId());

        int currentStock = stockMovementRepository
                .calculateCurrentStock(product.getId(), warehouse.getId());

        if (currentStock < request.quantity()) {
            throw new StockException("Insufficient stock");
        }

        StockMovement movement = StockMovement.builder()
                .type(StockMovementType.OUT)
                .product(product)
                .fromWarehouse(warehouse)
                .quantity(request.quantity())
                .createdAt(LocalDateTime.now())
                .build();

        return mapToResponse(stockMovementRepository.save(movement));
    }

    @Transactional
    public StockMovementResponse transfer(StockTransferRequest request) {
        if (request.fromWarehouseId().equals(request.toWarehouseId())) {
            throw new StockException("Source and destination warehouses must be different");
        }

        Product product = productService.getById(request.productId());
        Warehouse from = warehouseService.getById(request.fromWarehouseId());
        Warehouse to = warehouseService.getById(request.toWarehouseId());

        int currentStock = stockMovementRepository
                .calculateCurrentStock(product.getId(), from.getId());

        if (currentStock < request.quantity()) {
            throw new StockException("Insufficient stock for transfer");
        }

        StockMovement movement = StockMovement.builder()
                .type(StockMovementType.TRANSFER)
                .product(product)
                .fromWarehouse(from)
                .toWarehouse(to)
                .quantity(request.quantity())
                .createdAt(LocalDateTime.now())
                .build();

        return mapToResponse(stockMovementRepository.save(movement));
    }

    public StockLevelResponse getCurrentStock(Long productId, Long warehouseId) {
        int stock = stockMovementRepository
                .calculateCurrentStock(productId, warehouseId);

        return new StockLevelResponse(productId, warehouseId, stock);
    }

    private StockMovementResponse mapToResponse(StockMovement movement) {
        return new StockMovementResponse(
                movement.getId(),
                movement.getType().name(),
                movement.getQuantity(),
                movement.getCreatedAt(),
                movement.getProduct().getId(),
                movement.getFromWarehouse() != null ? movement.getFromWarehouse().getId() : null,
                movement.getToWarehouse() != null ? movement.getToWarehouse().getId() : null
        );
    }
}
