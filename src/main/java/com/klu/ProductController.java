package com.klu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductRepository repo;

    @PersistenceContext
    private EntityManager entityManager;

    // -------------------- CRUD OPERATIONS --------------------

    // Insert Product
    @PostMapping("/add")
    public Product addProduct(@RequestBody Product p){
        return repo.save(p);
    }

    // Get Product by ID
    @GetMapping("/product/{id}")
    public Product getProduct(@PathVariable int id){
        return repo.findById(id).orElse(null);
    }

    // Get all products
    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return repo.findAll();
    }

    // Update product
    @PutMapping("/update/{id}")
    public Product updateProduct(@PathVariable int id,@RequestBody Product p){

        Product prod = repo.findById(id).orElse(null);

        prod.setPrice(p.getPrice());
        prod.setQuantity(p.getQuantity());

        return repo.save(prod);
    }

    // Delete product
    @DeleteMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id){
        repo.deleteById(id);
        return "Product Deleted Successfully";
    }

    // -------------------- HQL SORTING --------------------

    // Sort by price ASC
    @GetMapping("/priceAsc")
    public List<Product> priceAscending(){
        return entityManager.createQuery(
                "FROM Product p ORDER BY p.price ASC", Product.class)
                .getResultList();
    }

    // Sort by price DESC
    @GetMapping("/priceDesc")
    public List<Product> priceDescending(){
        return entityManager.createQuery(
                "FROM Product p ORDER BY p.price DESC", Product.class)
                .getResultList();
    }

    // Sort by quantity DESC
    @GetMapping("/quantityDesc")
    public List<Product> quantityDescending(){
        return entityManager.createQuery(
                "FROM Product p ORDER BY p.quantity DESC", Product.class)
                .getResultList();
    }

    // -------------------- PAGINATION --------------------

    // First 3 products
    @GetMapping("/first3")
    public List<Product> firstThree(){
        return entityManager.createQuery(
                "FROM Product", Product.class)
                .setFirstResult(0)
                .setMaxResults(3)
                .getResultList();
    }

    // Next 3 products
    @GetMapping("/next3")
    public List<Product> nextThree(){
        return entityManager.createQuery(
                "FROM Product", Product.class)
                .setFirstResult(3)
                .setMaxResults(3)
                .getResultList();
    }

    // -------------------- AGGREGATE FUNCTIONS --------------------

    // Total product count
    @GetMapping("/countProducts")
    public Long totalProducts(){
        return entityManager.createQuery(
                "SELECT COUNT(p) FROM Product p", Long.class)
                .getSingleResult();
    }

    // Count products where quantity > 0
    @GetMapping("/availableProducts")
    public Long availableProducts(){
        return entityManager.createQuery(
                "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0", Long.class)
                .getSingleResult();
    }

    // Min and Max price
    @GetMapping("/minMaxPrice")
    public Object minMaxPrice(){
        return entityManager.createQuery(
                "SELECT MIN(p.price), MAX(p.price) FROM Product p")
                .getSingleResult();
    }

    // -------------------- GROUP BY --------------------

    @GetMapping("/groupByDescription")
    public List<Object> groupByDescription(){
        return entityManager.createQuery(
                "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description")
                .getResultList();
    }

    // -------------------- PRICE RANGE --------------------

    @GetMapping("/priceRange")
    public List<Product> priceRange(){
        return entityManager.createQuery(
                "FROM Product p WHERE p.price BETWEEN 1000 AND 50000", Product.class)
                .getResultList();
    }

    // -------------------- LIKE QUERIES --------------------

    // Names starting with L
    @GetMapping("/nameStart")
    public List<Product> nameStart(){
        return entityManager.createQuery(
                "FROM Product p WHERE p.name LIKE 'L%'", Product.class)
                .getResultList();
    }

    // Names ending with p
    @GetMapping("/nameEnd")
    public List<Product> nameEnd(){
        return entityManager.createQuery(
                "FROM Product p WHERE p.name LIKE '%p'", Product.class)
                .getResultList();
    }

    // Names containing 'top'
    @GetMapping("/nameContains")
    public List<Product> nameContains(){
        return entityManager.createQuery(
                "FROM Product p WHERE p.name LIKE '%top%'", Product.class)
                .getResultList();
    }

    // Names with exact length 5
    @GetMapping("/nameLength")
    public List<Product> nameLength(){
        return entityManager.createQuery(
                "FROM Product p WHERE LENGTH(p.name)=5", Product.class)
                .getResultList();
    }

}