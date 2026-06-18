package com.restaurant.stock.repository;

import com.restaurant.stock.entity.StockItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface StockItemRepository extends JpaRepository<StockItem, Long> {

    Optional<StockItem> findByNameIgnoreCase(String name);

    @Query("SELECT s FROM StockItem s WHERE s.currentQty <= s.lowAlert")
    List<StockItem> findLowStockItems();
}
