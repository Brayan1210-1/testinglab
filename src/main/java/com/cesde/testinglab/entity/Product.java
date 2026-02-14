package com.cesde.testinglab.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "product")
@Getter @Setter
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Double basePrice;

    private Boolean active = true;

    public Double calculatePriceWithVAT() {
        if (this.basePrice < 0) {
            throw new IllegalArgumentException("The base price cannot be negative");
        }

        return this.basePrice * 1.19;
    }
}
