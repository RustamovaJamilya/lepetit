package com.lepetit.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "customer_forms")
@Data
@NoArgsConstructor
public class CustomerForm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String allergies;
    private String flavorPreference;
    private String occasion;
    private String milkPreference;
    private String syrupPreference;

    private String recommendedDrink;
    private String recommendedDessert;
    private String aiExplanation;

    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}
