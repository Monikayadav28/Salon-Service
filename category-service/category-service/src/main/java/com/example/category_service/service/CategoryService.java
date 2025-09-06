package com.example.category_service.service;

import com.example.category_service.dto.SalonDTO;
import com.example.category_service.entity.Category;

import java.util.Set;

public interface CategoryService {


    Category saveCategory(Category category , SalonDTO salonDTO);

    Set<Category> getAllCategoryBySalon(Long id );

    Category getCategoryById(Long Id ) throws Exception;

    Void deletecategoryById(Long id , Long salonId) throws Exception;

}
