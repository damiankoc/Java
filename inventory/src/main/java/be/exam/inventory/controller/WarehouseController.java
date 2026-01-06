package be.exam.inventory.controller;

import be.exam.inventory.dto.WarehouseCreateRequest;
import be.exam.inventory.dto.WarehouseResponse;
import be.exam.inventory.service.WarehouseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
@RequiredArgsConstructor
public class WarehouseController {

    private final WarehouseService warehouseService;

    @PostMapping
    public WarehouseResponse create(@Valid @RequestBody WarehouseCreateRequest request) {
        return warehouseService.create(request);
    }

    @GetMapping
    public List<WarehouseResponse> getAll() {
        return warehouseService.findAll();
    }
}
