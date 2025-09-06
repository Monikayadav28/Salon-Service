package com.example.category_service.controller;

import com.example.category_service.dto.SalonDTO;
import com.example.category_service.entity.Category;
import com.example.category_service.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Set;

@RestController
@RequestMapping("api/categories/salon-owner")
public class SalonCategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping()
    public ResponseEntity <Category> createCategory(@RequestBody Category category ){

        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setId(1L);
        Category savedCategory = categoryService.saveCategory(category , salonDTO);

        return ResponseEntity.ok(savedCategory);
    }


    @DeleteMapping("{id}")
    public ResponseEntity <String > deleteCategory(@PathVariable Long id ) throws Exception {

        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setId(1L);
        categoryService.deletecategoryById(id , salonDTO.getId());

        return ResponseEntity.ok("category deleted successfully ");
    }
}
