package entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * Category entity class.
 * This class represents the 'category' table in the database.
 * Each instance of this class corresponds to one row in the category table.
 */
@Data
@Entity
@Table(name = "category")
public class Category {

    /**
     * The unique identifier for each category.
     * Auto-incremented by the database.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The name of the category (e.g. Fast Food, Pizza).
     */
    private String name;
}