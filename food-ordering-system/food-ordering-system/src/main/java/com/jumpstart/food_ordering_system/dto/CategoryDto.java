package com.jumpstart.food_ordering_system.dto;

import lombok.Data;

/**
 * CategoryDto (Data Transfer Object) class.
 * <p>
 * A DTO is used to transfer data between layers of the application.
 * Instead of exposing the Entity class directly to the outside world,
 * we use a DTO to control exactly what data gets sent in the API response.
 * For example, if the Category entity had sensitive or unnecessary fields,
 * the DTO allows us to only expose what is needed (id and name in this case).
 */
@Data
public final class CategoryDto {

    /**
     * The unique identifier of the category.
     */
    private Long id;

    /**
     * The name of the category (e.g. Fast Food, Pizza).
     */
    private String name;
}