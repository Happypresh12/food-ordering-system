# Research Day 03 - Menu Feature

---

## Q1. What is JPA? What is Hibernate? How are they related?

**JPA (Jakarta Persistence API)** is a specification — a set of rules and
interfaces that define how Java objects should be mapped to database tables.
It is not an implementation itself, just a standard.

**Hibernate** is the most popular implementation of JPA. It does the actual
work of converting Java objects to SQL queries and managing database
interactions.

**Relationship:** JPA defines the "what" (the rules), and Hibernate defines
the "how" (the actual implementation). Spring Boot uses Hibernate as the
default JPA provider.

---

## Q2. What is the difference between @Entity and @Table?

- `@Entity` tells JPA that this Java class represents a database table.
  Without it, JPA ignores the class completely.

- `@Table(name = "menus")` specifies the exact name of the database table
  this entity maps to. If omitted, JPA uses the class name as the table name.

In short: `@Entity` marks the class as a JPA entity, `@Table` customizes
which table it maps to.

---

## Q3. What is a foreign key? What is @ManyToOne? Give 2 real-world examples.

A **foreign key** is a column in one table that references the primary key
of another table. It creates a relationship between two tables and ensures
referential integrity.

`@ManyToOne` is a JPA annotation that maps a many-to-one relationship —
many records in one table can reference one record in another table.

**Example 1:** Many menu items can belong to one category.
A `menus` table has a `category_id` foreign key pointing to the `category` table.

**Example 2:** Many orders can belong to one customer.
An `orders` table has a `customer_id` foreign key pointing to the `customers` table.

---

## Q4. What does @JoinColumn(name = "category_id") do?

`@JoinColumn(name = "category_id")` tells JPA the name of the foreign key
column in the database table that links the two entities together.

Without it, JPA would generate a default column name which may not match
your database schema. By specifying `name = "category_id"`, we ensure the
foreign key column in the `menus` table is named exactly `category_id`.

---

## Q5. Why store price as BigDecimal and not double?

`double` is a floating-point type that cannot represent all decimal numbers
exactly. For example, `0.1 + 0.2` in double gives `0.30000000000000004`
due to binary floating-point precision issues.

For money, even tiny rounding errors are unacceptable — they can compound
over many transactions and cause incorrect totals.

`BigDecimal` stores numbers with exact precision, making it the correct
choice for financial calculations like prices, taxes, and totals.

---

## Q6. What does FetchType LAZY vs EAGER mean? What is the default for @ManyToOne?

- **EAGER** loading means the related entity is loaded from the database
  immediately when the parent entity is loaded, even if you don't need it.

- **LAZY** loading means the related entity is only loaded when you actually
  access it in your code. This is more efficient as it avoids unnecessary
  database queries.

**Default for @ManyToOne:** EAGER. This means when you load a Menu, its
Category is automatically loaded too. It is best practice to override this
with `fetch = FetchType.LAZY` for better performance.

---

## Q7. What is the N+1 query problem?

The N+1 query problem occurs when loading a list of entities triggers one
additional database query for each item in the list.

For example, if you load 10 menus (1 query), and then access the category
of each menu (10 more queries), you end up with 11 queries total instead of
just 1 or 2. This gets worse as data grows.

It is caused by EAGER fetching or accessing lazy-loaded relationships inside
a loop. Solutions include using JOIN FETCH in JPQL queries or using DTOs
that fetch everything in one query.

---

## Q8. What is dependency injection? Constructor injection vs field injection?

**Dependency Injection (DI)** is when Spring automatically provides
(injects) the objects a class needs, rather than the class creating them
itself.

**Field injection** uses `@Autowired` directly on a field:
```java
@Autowired
private CategoryRepository categoryRepository;
```

**Constructor injection** uses a constructor (or `@RequiredArgsConstructor`):
```java
private final CategoryRepository categoryRepository;
// Constructor provided by @RequiredArgsConstructor
```

**Constructor injection is preferred** because:
- Fields are `final` — immutable and thread-safe
- Makes dependencies explicit and visible
- Easier to test — you can pass mock dependencies directly
- Fails fast at startup if a dependency is missing

---

## Q9. What does @RequiredArgsConstructor (Lombok) do?

`@RequiredArgsConstructor` generates a constructor that includes all
fields marked as `final` or annotated with `@NonNull`.

This means instead of writing:
```java
public MenuServiceImpl(MenuRepository menuRepository, CategoryRepository categoryRepository) {
    this.menuRepository = menuRepository;
    this.categoryRepository = categoryRepository;
}
```

Lombok generates it automatically, keeping the code clean and concise.

---

## Q10. What is the role of the SERVICE layer? Why must it be separate from the controller?

The **service layer** contains the business logic of the application —
the rules, calculations, and decisions about how data should be processed.

It must be separate from the controller because:
- **Single Responsibility:** The controller should only handle HTTP — receiving
  requests and returning responses. Business logic belongs in the service.
- **Reusability:** Multiple controllers or scheduled tasks can reuse the same
  service method.
- **Testability:** Service logic can be unit tested independently without
  needing HTTP requests.
- **Maintainability:** Changes to business rules only affect the service layer,
  not the controller.

---

## Q11. Why MUST you validate that categoryId exists before saving a menu?

If you save a menu with a `categoryId` that does not exist in the database,
you will get a database-level foreign key constraint violation error. This
produces an ugly, unhandled error response.

By checking first with `findById(categoryId)` and throwing a
`CategoryNotFoundException`, you return a clean, meaningful 404 response
to the client with a helpful message, rather than a confusing 500 server error.

---

## Q12. Difference between save() and saveAndFlush()?

- `save()` saves the entity to the persistence context (Hibernate's memory)
  and schedules the SQL INSERT/UPDATE. The actual SQL may be sent to the
  database later, when the transaction commits.

- `saveAndFlush()` saves the entity AND immediately sends the SQL to the
  database within the current transaction. Use this when you need the
  database to reflect changes immediately, such as when another query in
  the same transaction depends on the saved data.

For most cases `save()` is sufficient and preferred.

---

## Q13. Why write private mapper methods (entity <-> dto)?

Private mapper methods keep the conversion logic in one place. Without them,
the same mapping code (e.g. setting id, name, price) would be copied in
every service method — making the code repetitive and hard to maintain.

If a field is added or renamed, you only update the mapper method in one
place instead of hunting through every method.

It also makes the service methods cleaner and easier to read since the
mapping details are hidden inside the private helper.

---

## Self-Quiz Answers

**Q1. Why didn't we add @OneToMany on Category for menus?**
We used a unidirectional relationship — Menu knows about Category, but
Category does not know about Menu. Adding `@OneToMany` on Category would
make it bidirectional, which adds complexity, can cause infinite JSON
serialization loops, and is only needed if you specifically need to load
menus from a Category object. Since we don't need that, we keep it simple.

**Q2. What would ddl-auto = create-drop do? When would you use it?**
It creates the database tables when the application starts and drops
(deletes) them when the application stops. All data is lost on every restart.
It is useful during early development or testing when you want a fresh
database every run, but should never be used in production.

**Q3. If you delete a Category that has menus, what happens by default?**
By default, the database will throw a foreign key constraint violation error
because menus still reference that category. To handle this, you would need
to either delete the menus first, set the foreign key to null, or configure
cascade delete on the relationship.

**Q4. Why is BigDecimal better than double for storing money values?**
`double` uses binary floating-point which cannot represent many decimal
fractions exactly, causing tiny rounding errors. For money, these errors
are unacceptable as they compound over many transactions. `BigDecimal`
stores exact decimal values with full precision, making calculations
reliable and accurate.
