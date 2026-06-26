package com.jumpstart.food_ordering_system.service;

import com.jumpstart.food_ordering_system.dto.CategoryDto;


import java.util.List;

/**
 * CategoryService interface.
 * <p>
 * The service layer contains the business logic of the application.
 * This interface defines the contract (methods) that the service must implement.
 * Using an interface makes the code loosely coupled and easier to test.
 */




    /**
     * Retrieves all categories from the database.
     *
     * @return a list of CategoryDto objects
     */
package com.jumpstart.food_ordering_system.service;

import com.jumpstart.food_ordering_system.dto.CategoryDto;
import java.util.List;

public interface CategoryService {

    List<CategoryDto> getAllCategories();

    // Add this new method
    CategoryDto getCategoryById(Long id);
}

