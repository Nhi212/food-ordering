package com.dorm.food_ordering.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
@Entity
@Table(name = "shops")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Shop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 1000)
    private String description;

    private String address;

    private String phone;

    private String logo;

    private Boolean active = true;

    @OneToOne
    @JoinColumn(name = "owner_id")
    private User owner;
    @OneToMany(
            mappedBy = "shop",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Menu> menus;
}