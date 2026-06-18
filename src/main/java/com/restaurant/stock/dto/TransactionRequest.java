package com.restaurant.stock.dto;

import com.restaurant.stock.entity.TransactionType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class TransactionRequest {

    @NotNull
    private Long stockItemId;

    @NotNull
    private TransactionType type;

    @NotNull
    @Positive
    private Double quantity;

    private String note;
}
