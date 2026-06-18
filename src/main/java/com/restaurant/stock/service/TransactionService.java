package com.restaurant.stock.service;

import com.restaurant.stock.dto.TransactionRequest;
import com.restaurant.stock.entity.StockItem;
import com.restaurant.stock.entity.Transaction;
import com.restaurant.stock.entity.TransactionType;
import com.restaurant.stock.exception.InsufficientStockException;
import com.restaurant.stock.repository.StockItemRepository;
import com.restaurant.stock.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final StockItemRepository stockItemRepository;
    private final StockItemService stockItemService;

    @Transactional
    public Transaction record(TransactionRequest request) {
        StockItem item = stockItemService.findById(request.getStockItemId());

        if (request.getType() == TransactionType.OUT && item.getCurrentQty() < request.getQuantity()) {
            throw new InsufficientStockException(
                    "Not enough stock for " + item.getName() + ": available " + item.getCurrentQty()
                            + " " + item.getUnit() + ", requested " + request.getQuantity());
        }

        double delta = request.getType() == TransactionType.IN ? request.getQuantity() : -request.getQuantity();
        item.setCurrentQty(item.getCurrentQty() + delta);
        stockItemRepository.save(item);

        Transaction transaction = Transaction.builder()
                .stockItem(item)
                .type(request.getType())
                .quantity(request.getQuantity())
                .note(request.getNote())
                .build();
        return transactionRepository.save(transaction);
    }

    public List<Transaction> findByStockItem(Long stockItemId) {
        stockItemService.findById(stockItemId);
        return transactionRepository.findByStockItemIdOrderByCreatedAtDesc(stockItemId);
    }

    public List<Transaction> findAll() {
        return transactionRepository.findAll();
    }
}
