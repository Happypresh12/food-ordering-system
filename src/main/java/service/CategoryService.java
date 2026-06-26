package com.jumpstart.food_ordering_system.service;

import com.jumpstart.food_ordering_system.dto.CategoryDto;
import java.util.List;

/**
 * CategoryService interface.
 *
 * The service layer contains the business logic of the application.
 * This interface defines the contract (methods) that the service must implement.
 * Using an interface makes the code loosely coupled and easier to test.
 */
public interface CategoryService {

    /**
     * Retrieves all categories from the database.
     * @return a list of CategoryDto objects
     */
    List<CategoryDto> getAllCategories();
}
package com.jumpstart.food_ordering_system.service;

import com.jumpstart.food_ordering_system.dto.CategoryDto;
import java.util.List;

public interface CategoryService {

    List<CategoryDto> getAllCategories();

    // Add this new method
    CategoryDto getCategoryById(Long id);
}
package com.jumpstart.food_ordering_system.service;

import com.jumpstart.food_ordering_system.dto.CategoryDto;
import java.util.List;

public interface CategoryService {

    List<CategoryDto> getAllCategories();
    CategoryDto getCategoryById(Long id);

    // Add this new method
    CategoryDto addCategory(CategoryDto dto);
}
package com.jumpstart.food_ordering_system.service;

import com.jumpstart.food_ordering_system.dto.CategoryDto;
import java.util.List;

public interface CategoryService {

    List<CategoryDto> getAllCategories();
    CategoryDto getCategoryById(Long id);
    CategoryDto addCategory(CategoryDto dto);

    // Add this new method
    CategoryDto updateCategory(Long id, CategoryDto dto);
}
package com.jumpstart.food_ordering_system.service;

import com.jumpstart.food_ordering_system.dto.CategoryDto;
import java.util.List;

public interface CategoryService {

    List<CategoryDto> getAllCategories();
    CategoryDto getCategoryById(Long id);
    CategoryDto addCategory(CategoryDto dto);
    CategoryDto updateCategory(Long id, CategoryDto dto);

    // Add this new method
    void deleteCategory(Long id);
}