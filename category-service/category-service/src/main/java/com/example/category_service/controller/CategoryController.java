package com.example.category_service.controller;

import com.example.category_service.entity.Category;
import com.example.category_service.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("api/categories")
public class CategoryController {


    @Autowired
    private CategoryService categoryService;

    @GetMapping("/salon/{id}")
    public ResponseEntity<Set<Category>> getCategoriesBySalon(@PathVariable Long id ){

        Set<Category> categories = categoryService.getAllCategoryBySalon(id);

        return ResponseEntity.ok(categories);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id ) throws Exception {

        Category category = categoryService.getCategoryById(id);

        return ResponseEntity.ok(category);
    }
}

