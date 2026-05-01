package com.example.food_api.dto.io;

import java.util.List;
import com.example.food_api.infraestructure.entitys.FoodEntity;

public record FindManyFoodsOutputDTO(
    List<FoodEntity> foods,
    long totalCount
) {
}
