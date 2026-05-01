package com.example.food_api.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.food_api.services.FoodService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.food_api.dto.request.*;
import com.example.food_api.infraestructure.entitys.FoodEntity;
import com.example.food_api.dto.io.*;



@RestController
@RequestMapping("/food")
public class FoodController{
    @Autowired
    FoodService foodService;

    @GetMapping("/total-price")
    public ResponseEntity<String> calculateTotalPrice(
        @RequestParam("produto") 
        @NotBlank 
        String product,

        @RequestParam("quantidade") 
        @Positive(message = "Quantidade deve ser maior do que 0.")
        Double quantity
    ) {
        return ResponseEntity.ok(foodService.calculateTotalPrice(new CalculateTotalPriceInputDTO(product, quantity)));
    }

    @PostMapping()
    public ResponseEntity<String> createFood(@RequestBody @Valid CreateFoodRequestDTO request) {
        return ResponseEntity.ok(
            foodService.createFood(
                new CreateFoodInputDTO(
                    request.name(), 
                    request.price()
                )
            )
        );
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<FoodEntity> findById(@PathVariable String id) throws Exception{
        return ResponseEntity.ok(foodService.findById(id));
    }
    
    @GetMapping()
    public ResponseEntity<FindManyFoodsOutputDTO> findMany(
        @RequestParam(defaultValue = "0")
        Integer skip,

        @RequestParam(defaultValue = "3")
        Integer take,

        @RequestParam(required = false)
        String name
    ) {
        return ResponseEntity.ok(foodService.findMany(skip, take, name));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) throws Exception{
        return ResponseEntity.ok(foodService.delete(id));
    }
}