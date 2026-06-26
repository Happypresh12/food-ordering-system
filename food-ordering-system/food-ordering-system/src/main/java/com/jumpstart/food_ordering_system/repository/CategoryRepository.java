package com.jumpstart.food_ordering_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * CategoryRepository interface.
 * The repository layer is responsible for communicating directly with the database.
 * By extending JpaRepository, Spring Data JPA automatically provides us with
 * built-in methods for common database operations such as:
 * - findAll()     → retrieve all records
 * - findById()    → retrieve a single record by ID
 * - save()        → insert or update a record
 * - deleteById()  → delete a record by ID
 * We do not need to write any SQL — Spring handles it all for us.
 */
@Repository
public interface CategoryRepository extends JpaRepository<repository.Category, Long> {

}
