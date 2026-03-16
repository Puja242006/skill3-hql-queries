package com.klu;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HQLService {

    @PersistenceContext
    private EntityManager entityManager;

    // Sort by price ascending
    public List<Product> priceAscending(){
        return entityManager.createQuery(
                "FROM Product p ORDER BY p.price ASC", Product.class)
                .getResultList();
    }

    // Sort by price descending
    public List<Product> priceDescending(){
        return entityManager.createQuery(
                "FROM Product p ORDER BY p.price DESC", Product.class)
                .getResultList();
    }

}