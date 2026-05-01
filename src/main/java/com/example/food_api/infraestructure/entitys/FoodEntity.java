package com.example.food_api.infraestructure.entitys;

import java.util.UUID;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.food_api.dto.io.CreateFoodInputDTO;

@Entity
@Table(name = "food")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FoodEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @Column(name="name", nullable = false, unique = true)
    private String name;

    @Column(name="price", nullable = false)
    private double price;

    public FoodEntity(CreateFoodInputDTO input) {
        this.name = input.name();
        this.price = input.price();
    }
}
