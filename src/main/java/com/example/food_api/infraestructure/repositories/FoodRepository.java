package com.example.food_api.infraestructure.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.food_api.infraestructure.entitys.FoodEntity;
import java.util.UUID;

public interface FoodRepository extends JpaRepository<FoodEntity, UUID> {
    FoodEntity findByNameIgnoreCase(String name);

    Page<FoodEntity> findByNameContainingIgnoreCase(String name, Pageable pageable);

    long countByNameContainingIgnoreCase(String name);
}
