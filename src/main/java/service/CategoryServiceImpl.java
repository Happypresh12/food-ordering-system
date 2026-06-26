package com.jumpstart.food_ordering_system.service;

import com.jumpstart.food_ordering_system.dto.CategoryDto;
import com.jumpstart.food_ordering_system.entity.Category;
import com.jumpstart.food_ordering_system.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * CategoryServiceImpl class.
 *
 * This class implements the CategoryService interface.
 * The service layer sits between the Controller and the Repository.
 * Its responsibilities are:
 * - Fetch data from the repository (database)
 * - Convert Entity objects into DTO objects
 * - Return the data to the controller
 *
 * We never return raw Entity objects to the controller —
 * we always convert them to DTOs first.
 */
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    /**
     * Injecting the CategoryRepository using constructor injection.
     * @RequiredArgsConstructor (Lombok) handles this automatically.
     */
    private final CategoryRepository categoryRepository;

    /**
     * Retrieves all categories from the database and converts them to DTOs.
     * @return a list of CategoryDto objects
     */
    @Override
    public List<CategoryDto> getAllCategories() {

        // Step 1: Fetch all Category entities from the database
        List<Category> categories = categoryRepository.findAll();

        // Step 2: Create an empty list to hold the DTOs
        List<CategoryDto> categoryDtos = new ArrayList<>();

        // Step 3: Loop through each entity and convert it to a DTO
        for (Category category : categories) {
            CategoryDto dto = new CategoryDto();
            dto.setId(category.getId());
            dto.setName(category.getName());
            categoryDtos.add(dto);
        }

        // Step 4: Return the list of DTOs
        return categoryDtos;
    }
}
@Override
public CategoryDto getCategoryById(Long id) {
    // Find category or throw exception if not found
    Category category = categoryRepository.findById(id)
            .orElseThrow(() -> new CategoryNotFoundException(
                    "Category not found with id: " + id));

    // Convert entity to DTO and return
    CategoryDto dto = new CategoryDto();
    dto.setId(category.getId());
    dto.setName(category.getName());
    return dto;
}
@Override
public CategoryDto addCategory(CategoryDto dto) {
    // Step 1: Map DTO to Entity
    Category category = new Category();
    category.setName(dto.getName());

    // Step 2: Save entity to database
    Category savedCategory = categoryRepository.save(category);

    // Step 3: Map saved entity back to DTO and return
    CategoryDto responseDto = new CategoryDto();
    responseDto.setId(savedCategory.getId());
    responseDto.setName(savedCategory.getName());
    return responseDto;
}
@Override
public CategoryDto updateCategory(Long id, CategoryDto dto) {
    // Step 1: Find existing category or throw exception
    Category category = categoryRepository.findById(id)
            .orElseThrow(() -> new CategoryNotFoundException(
                    "Category not found with id: " + id));

    // Step 2: Update the name
    category.setName(dto.getName());

    // Step 3: Save updated entity
    Category updatedCategory = categoryRepository.save(category);

    // Step 4: Map to DTO and return
    CategoryDto responseDto = new CategoryDto();
    responseDto.setId(updatedCategory.getId());
    responseDto.setName(updatedCategory.getName());
    return responseDto;
}
@Override
public void deleteCategory(Long id) {
    // Step 1: Find category or throw exception if not found
    Category category = categoryRepository.findById(id)
            .orElseThrow(() -> new CategoryNotFoundException(
                    "Category not found with id: " + id));

    // Step 2: Delete the category
    categoryRepository.delete(category);
}