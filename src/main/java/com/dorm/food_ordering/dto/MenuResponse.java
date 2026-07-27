package com.dorm.food_ordering.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class MenuResponse {

    private Long id;

    private String name;

    private String description;

    private BigDecimal price;

    private String image;

    private Boolean available;

    private Long shopId;

}