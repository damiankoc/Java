package be.exam.inventory.service;

import be.exam.inventory.dto.WarehouseCreateRequest;
import be.exam.inventory.dto.WarehouseResponse;
import be.exam.inventory.entity.Warehouse;
import be.exam.inventory.exception.NotFoundException;
import be.exam.inventory.repository.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;

    public WarehouseResponse create(WarehouseCreateRequest request) {
        Warehouse warehouse = Warehouse.builder()
                .name(request.name())
                .build();

        Warehouse saved = warehouseRepository.save(warehouse);
        return mapToResponse(saved);
    }

    public List<WarehouseResponse> findAll() {
        return warehouseRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public Warehouse getById(Long id) {
        return warehouseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Warehouse not found"));
    }

    private WarehouseResponse mapToResponse(Warehouse warehouse) {
        return new WarehouseResponse(
                warehouse.getId(),
                warehouse.getName()
        );
    }
}
