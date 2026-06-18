package com.restaurant.stock.controller;

import com.restaurant.stock.dto.TransactionRequest;
import com.restaurant.stock.entity.Transaction;
import com.restaurant.stock.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping
    public List<Transaction> getAll() {
        return transactionService.findAll();
    }

    @GetMapping("/stock-item/{stockItemId}")
    public List<Transaction> getByStockItem(@PathVariable Long stockItemId) {
        return transactionService.findByStockItem(stockItemId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction record(@Valid @RequestBody TransactionRequest request) {
        return transactionService.record(request);
    }
}
