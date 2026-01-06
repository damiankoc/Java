package be.exam.inventory.service;

import be.exam.inventory.dto.StockOutRequest;
import be.exam.inventory.dto.StockTransferRequest;
import be.exam.inventory.entity.Product;
import be.exam.inventory.entity.StockMovement;
import be.exam.inventory.entity.Warehouse;
import be.exam.inventory.entity.enums.StockMovementType;
import be.exam.inventory.exception.StockException;
import be.exam.inventory.repository.StockMovementRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StockServiceTest {

    @Mock
    private StockMovementRepository stockMovementRepository;

    @Mock
    private ProductService productService;

    @Mock
    private WarehouseService warehouseService;

    @InjectMocks
    private StockService stockService;

    @Test
    void stockOut_shouldThrow_whenInsufficientStock() {
        // Arrange
        Long productId = 1L;
        Long warehouseId = 10L;

        Product product = Product.builder().id(productId).name("P").sku("SKU1").build();
        Warehouse warehouse = Warehouse.builder().id(warehouseId).name("W").build();

        when(productService.getById(productId)).thenReturn(product);
        when(warehouseService.getById(warehouseId)).thenReturn(warehouse);

        when(stockMovementRepository.calculateCurrentStock(productId, warehouseId))
                .thenReturn(2); // stock actuel = 2

        // Act + Assert
        StockOutRequest req = new StockOutRequest(productId, warehouseId, 5);

        StockException ex = assertThrows(StockException.class, () -> stockService.stockOut(req));
        assertEquals("Insufficient stock", ex.getMessage());

        verify(stockMovementRepository, never()).save(any());
    }

    @Test
    void transfer_shouldSaveTransferMovement_whenStockEnough() {
        // Arrange
        Long productId = 1L;
        Long fromId = 10L;
        Long toId = 20L;

        Product product = Product.builder().id(productId).name("P").sku("SKU1").build();
        Warehouse from = Warehouse.builder().id(fromId).name("FROM").build();
        Warehouse to = Warehouse.builder().id(toId).name("TO").build();

        when(productService.getById(productId)).thenReturn(product);
        when(warehouseService.getById(fromId)).thenReturn(from);
        when(warehouseService.getById(toId)).thenReturn(to);

        when(stockMovementRepository.calculateCurrentStock(productId, fromId))
                .thenReturn(10); // stock suffisant

        when(stockMovementRepository.save(any(StockMovement.class)))
                .thenAnswer(inv -> {
                    StockMovement sm = inv.getArgument(0);
                    sm.setId(999L);
                    return sm;
                });

        // Act
        StockTransferRequest req = new StockTransferRequest(productId, fromId, toId, 3);
        var resp = stockService.transfer(req);

        // Assert: type + liens + quantité
        assertEquals(999L, resp.id());
        assertEquals("TRANSFER", resp.type());
        assertEquals(3, resp.quantity());
        assertEquals(productId, resp.productId());
        assertEquals(fromId, resp.fromWarehouseId());
        assertEquals(toId, resp.toWarehouseId());

        // Capture pour vérifier l'objet sauvegardé
        ArgumentCaptor<StockMovement> captor = ArgumentCaptor.forClass(StockMovement.class);
        verify(stockMovementRepository).save(captor.capture());

        StockMovement saved = captor.getValue();
        assertEquals(StockMovementType.TRANSFER, saved.getType());
        assertEquals(3, saved.getQuantity());
        assertEquals(productId, saved.getProduct().getId());
        assertEquals(fromId, saved.getFromWarehouse().getId());
        assertEquals(toId, saved.getToWarehouse().getId());
        assertNotNull(saved.getCreatedAt());
    }
}
