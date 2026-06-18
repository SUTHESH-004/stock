package com.restaurant.stock.controller;
import com.restaurant.stock.dto.StockItemRequest;
import com.restaurant.stock.entity.StockItem;
import com.restaurant.stock.service.StockItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-items")
@RequiredArgsConstructor
public class StockItemController {

    private final StockItemService stockItemService;

    @GetMapping
    public List<StockItem> getAll() {
        return stockItemService.findAll();
    }

    @GetMapping("/low-stock")
    public List<StockItem> getLowStock() {
        return stockItemService.findLowStock();
    }

    @GetMapping("/{id}")
    public StockItem getOne(@PathVariable Long id) {
        return stockItemService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StockItem create(@Valid @RequestBody StockItemRequest request) {
        return stockItemService.create(request);
    }

    @PutMapping("/{id}")
    public StockItem update(@PathVariable Long id, @Valid @RequestBody StockItemRequest request) {
        return stockItemService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        stockItemService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
