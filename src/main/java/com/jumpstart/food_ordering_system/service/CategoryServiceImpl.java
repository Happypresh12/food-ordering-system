package com.jumpstart.food_ordering_system.service;

import jakarta.persistence.*;

@Entity
@Table(name = "category")
public class CategoryServiceImpl {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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