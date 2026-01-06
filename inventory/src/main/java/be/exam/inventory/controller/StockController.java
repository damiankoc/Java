package be.exam.inventory.controller;

import be.exam.inventory.dto.*;
import be.exam.inventory.service.StockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @PostMapping("/movements/in")
    public StockMovementResponse stockIn(
            @Valid @RequestBody StockInRequest request) {
        return stockService.stockIn(request);
    }

    @PostMapping("/movements/out")
    public StockMovementResponse stockOut(
            @Valid @RequestBody StockOutRequest request) {
        return stockService.stockOut(request);
    }

    @PostMapping("/movements/transfer")
    public StockMovementResponse transfer(
            @Valid @RequestBody StockTransferRequest request) {
        return stockService.transfer(request);
    }

    @GetMapping("/stock")
    public StockLevelResponse getStock(
            @RequestParam Long productId,
            @RequestParam Long warehouseId) {
        return stockService.getCurrentStock(productId, warehouseId);
    }
}
