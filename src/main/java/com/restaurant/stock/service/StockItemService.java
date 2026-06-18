package com.restaurant.stock.service;

import com.restaurant.stock.dto.StockItemRequest;
import com.restaurant.stock.entity.StockItem;
import com.restaurant.stock.exception.NotFoundException;
import com.restaurant.stock.repository.StockItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockItemService {

    private final StockItemRepository stockItemRepository;

    public List<StockItem> findAll() {
        return stockItemRepository.findAll();
    }

    public StockItem findById(Long id) {
        return stockItemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Stock item not found: " + id));
    }

    public List<StockItem> findLowStock() {
        return stockItemRepository.findLowStockItems();
    }

    @Transactional
    public StockItem create(StockItemRequest request) {
        StockItem item = StockItem.builder()
                .name(request.getName())
                .unit(request.getUnit())
                .currentQty(request.getCurrentQty())
                .lowAlert(request.getLowAlert())
                .build();
        return stockItemRepository.save(item);
    }

    @Transactional
    public StockItem update(Long id, StockItemRequest request) {
        StockItem item = findById(id);
        item.setName(request.getName());
        item.setUnit(request.getUnit());
        item.setCurrentQty(request.getCurrentQty());
        item.setLowAlert(request.getLowAlert());
        return stockItemRepository.save(item);
    }

    @Transactional
    public void delete(Long id) {
        StockItem item = findById(id);
        stockItemRepository.delete(item);
    }
}
