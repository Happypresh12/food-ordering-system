import org.springframework.http.HttpStatus;
package com.jumpstart.food_ordering_system.controller;

import com.jumpstart.food_ordering_system.dto.CategoryDto;
import com.jumpstart.food_ordering_system.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * CategoryController class.
 *
 * The controller layer is the entry point for all incoming HTTP requests.
 * It is responsible for:
 * - Receiving HTTP requests from the client (browser, Postman, etc.)
 * - Calling the appropriate service method to process the request
 * - Returning the response back to the client
 *
 * The controller should NOT contain any business logic —
 * it simply delegates work to the service layer.
 *
 * @RestController combines @Controller and @ResponseBody,
 * meaning all methods return data (JSON) directly.
 *
 * @RequestMapping("/api/category") maps all endpoints
 * in this controller to start with /api/category.
 */
@RestController
@RequestMapping("/api/category")
@RequiredArgsConstructor
public class CategoryController {

    /**
     * Injecting CategoryService using constructor injection.
     * @RequiredArgsConstructor (Lombok) handles this automatically.
     */
    private final CategoryService categoryService;

    /**
     * GET /api/category
     *
     * This endpoint retrieves all categories from the database
     * and returns them as a JSON list.
     *
     * @return ResponseEntity containing a list of CategoryDto objects
     */
    @GetMapping
    public ResponseEntity<List<CategoryDto>> getAllCategories() {
        List<CategoryDto> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(categories);
    }
}
@GetMapping("/{id}")
public ResponseEntity<CategoryDto> getCategoryById(@PathVariable Long id) {
    CategoryDto category = categoryService.getCategoryById(id);
    return ResponseEntity.ok(category);
}
@GetMapping("/{id}")
public ResponseEntity<CategoryDto> getCategoryById(@PathVariable Long id) {
    CategoryDto category = categoryService.getCategoryById(id);
    return ResponseEntity.ok(category);
}
@PostMapping
public ResponseEntity<CategoryDto> addCategory(@RequestBody CategoryDto dto) {
    CategoryDto savedCategory = categoryService.addCategory(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(savedCategory);
}
@PostMapping
public ResponseEntity<CategoryDto> addCategory(@RequestBody @Valid CategoryDto dto) {
    CategoryDto savedCategory = categoryService.addCategory(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(savedCategory);
}
@PutMapping("/{id}")
public ResponseEntity<CategoryDto> updateCategory(
        @PathVariable Long id,
        @RequestBody @Valid CategoryDto dto) {
    CategoryDto updatedCategory = categoryService.updateCategory(id, dto);
    return ResponseEntity.ok(updatedCategory);
}
@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
    categoryService.deleteCategory(id);
    return ResponseEntity.noContent().build();
}