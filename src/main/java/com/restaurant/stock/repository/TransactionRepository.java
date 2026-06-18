package com.restaurant.stock.repository;

import com.restaurant.stock.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByStockItemIdOrderByCreatedAtDesc(Long stockItemId);
}
