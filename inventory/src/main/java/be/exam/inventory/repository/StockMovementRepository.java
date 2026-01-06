package be.exam.inventory.repository;

import be.exam.inventory.entity.StockMovement;
import be.exam.inventory.entity.enums.StockMovementType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {

    /**
     * Stock = IN + TRANSFER (to) - OUT - TRANSFER (from)
     */
    @Query("""
        SELECT COALESCE(SUM(
            CASE
                WHEN sm.type = 'IN' AND sm.toWarehouse.id = :warehouseId THEN sm.quantity
                WHEN sm.type = 'OUT' AND sm.fromWarehouse.id = :warehouseId THEN -sm.quantity
                WHEN sm.type = 'TRANSFER' AND sm.toWarehouse.id = :warehouseId THEN sm.quantity
                WHEN sm.type = 'TRANSFER' AND sm.fromWarehouse.id = :warehouseId THEN -sm.quantity
                ELSE 0
            END
        ), 0)
        FROM StockMovement sm
        WHERE sm.product.id = :productId
    """)
    int calculateCurrentStock(
            @Param("productId") Long productId,
            @Param("warehouseId") Long warehouseId
    );
}
