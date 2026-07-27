package com.dorm.food_ordering.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ShopResponse {

    private Long id;

    private String name;

    private String address;

    private String phone;

    private String description;

    private String logo;

    private Boolean active;

    private String ownerEmail;
}