package com.example.food_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record CreateFoodRequestDTO(
  @NotBlank()
  String name,

  @Positive()
  Double price
) {
  
}
