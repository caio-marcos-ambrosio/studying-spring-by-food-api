package com.example.food_api.services;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.example.food_api.infraestructure.repositories.FoodRepository;
import com.example.food_api.infraestructure.entitys.FoodEntity;
import com.example.food_api.dto.io.CalculateTotalPriceInputDTO;
import com.example.food_api.dto.io.CreateFoodInputDTO;
import com.example.food_api.dto.io.FindManyFoodsOutputDTO;

@Service
public class FoodService {
    @Autowired
    FoodRepository foodRepository;

    public String calculateTotalPrice(
        CalculateTotalPriceInputDTO input
    ){
        String product = input.product().trim();

        FoodEntity food = foodRepository.findByNameIgnoreCase(input.product().trim());
        
        double productPrice = food != null ? food.getPrice() : -1;

        if (productPrice == -1) return "Produto não encontrado.";

        double totalPrice = productPrice * input.quantity() * (input.quantity() > 10 ? 0.95 : 1);

        return String.format("Você comprou %.2fkg de %s por R$%.2f.", input.quantity(), product, totalPrice);
    }

    public String createFood(CreateFoodInputDTO input) {
        FoodEntity existingFood = foodRepository.findByNameIgnoreCase(input.name().trim());

        if (existingFood != null) return "Produto já existe.";

        FoodEntity food = new FoodEntity(input);
        foodRepository.save(food);
        return "Produto criado com sucesso.";
    }

    public FoodEntity findById(String id) throws Exception{
        FoodEntity food = foodRepository.findById(UUID.fromString(id)).orElseThrow(
            () -> new Exception("Produto não encontrado")
        );

        return food;
    }

    public FindManyFoodsOutputDTO findMany(
        Integer skip,
        Integer take,
        String name
    ){
        Pageable pageable = PageRequest.of(skip, take);

        if (name != null && !name.isBlank()) {
            List<FoodEntity> foods = foodRepository.findByNameContainingIgnoreCase(name, pageable).getContent();
            long totalCount = foodRepository.countByNameContainingIgnoreCase(name);
            
            return new FindManyFoodsOutputDTO(foods, totalCount);
        }

        List<FoodEntity> foods = foodRepository.findAll(pageable).getContent();
        long totalCount = foodRepository.count();
        
        return new FindManyFoodsOutputDTO(foods, totalCount);
    }

    public String delete(String id) throws Exception{
        FoodEntity food = findById(id);

        this.foodRepository.delete(food);

        return "Deletado com sucesso";
    }
}