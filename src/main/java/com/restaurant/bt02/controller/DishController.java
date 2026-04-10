//package com.restaurant.bt02.controller;
//
//import com.restaurant.bt02.model.Dish;
//import com.restaurant.bt02.service.DishService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//
//import java.util.List;
//
//@Controller
//public class DishController {
//
//    @Autowired
//    private DishService dishService;
//
//    @GetMapping("/bai2/dishes")
//    public String showDishList(Model model) {
//        List<Dish> dishes = dishService.getAllDishes();
//        model.addAttribute("dishes", dishes);
//        return "/templates/bt03/dish-list.html";
//    }
//}
//
