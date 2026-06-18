package com.restaurant.stock.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class StockItemRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String unit;

    @NotNull
    @PositiveOrZero
    private Double currentQty;

    @NotNull
    @PositiveOrZero
    private Double lowAlert;
}
