package com.example.category_service.service.impl;

import com.example.category_service.dto.SalonDTO;
import com.example.category_service.entity.Category;
import com.example.category_service.repository.CategoryRepository;
import com.example.category_service.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;


    @Override
    public Category saveCategory(Category category, SalonDTO salonDTO) {
        Category category1 = new Category();
        category1.setName(category.getName());
        category1.setSalonId(category.getSalonId());
        category1.setImage(category.getImage());


        return categoryRepository.save(category1);
    }

    @Override
    public Set<Category> getAllCategoryBySalon(Long id) {
        return categoryRepository.findBySalonId(id);
    }

    @Override
    public Category getCategoryById(Long id) throws Exception {
        Category category = categoryRepository.findById(id).orElse(null);

        if (category == null){
            throw new Exception("category not exist with id " + id);

        }

        return category;
    }

    @Override
    public Void deletecategoryById(Long id , Long salonId) throws Exception {
      Category category=  getCategoryById(id);

      if (!category.getSalonId().equals(salonId)){
        throw new Exception("you don't have permission ");
      }
        categoryRepository.deleteById(id);


        return null;
    }
}
