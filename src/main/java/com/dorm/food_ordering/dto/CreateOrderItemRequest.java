package com.dorm.food_ordering.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateOrderItemRequest {

    @NotNull
    private Long menuId;

    @NotNull
    @Min(1)
    private Integer quantity;

}