package com.example.foodapp.controller;

import com.example.foodapp.model.Food;
import com.example.foodapp.service.FoodService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodController {

    private final FoodService service;

    public FoodController(FoodService service) {
        this.service = service;
    }

    @GetMapping("/recommend")
    public List<Food> getFood(
            @RequestParam String mood,
            @RequestParam String weather,
            @RequestParam int calories,
            @RequestParam int budget) {

        return service.recommendFood(mood, weather, calories, budget);
    }
}
