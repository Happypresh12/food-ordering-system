package com.jumpstart.food_ordering_system.dto;

import lombok.Data;

/**
 * CategoryDto (Data Transfer Object) class.
 *
 * A DTO is used to transfer data between layers of the application.
 * Instead of exposing the Entity class directly to the outside world,
 * we use a DTO to control exactly what data gets sent in the API response.
 *
 * For example, if the Category entity had sensitive or unnecessary fields,
 * the DTO allows us to only expose what is needed (id and name in this case).
 */
@Data
public class CategoryDto {

    /**
     * The unique identifier of the category.
     */
    private Long id;

    /**
     * The name of the category (e.g. Fast Food, Pizza).
     */
    private String name;
}
package com.jumpstart.food_ordering_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * CategoryDto (Data Transfer Object) class.
 * Contains validation annotations to ensure
 * only valid data is accepted by the API.
 */
@Data
public class CategoryDto {

    private Long id;

    @NotBlank(message = "Category name is required")
    @Size(min = 2, max = 50, message = "Name must be 2-50 characters")
    private String name;
}