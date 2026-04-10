package com.restaurant.bt03.service;

import com.restaurant.bt03.model.Dish;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class AdminDishService {
    private List<Dish> dishes = Arrays.asList(
            new Dish(1L, "Phở bò", 45000.0, true),
            new Dish(2L, "Bún chả", 40000.0, false),
            new Dish(3L, "Nem rán", 30000.0, true)
    );

    public Optional<Dish> findById(Long id) {
        return dishes.stream().filter(d -> d.getId().equals(id)).findFirst();
    }
}