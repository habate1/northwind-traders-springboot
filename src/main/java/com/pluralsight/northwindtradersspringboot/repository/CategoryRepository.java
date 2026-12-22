package com.pluralsight.northwindtradersspringboot.repository;

import com.pluralsight.northwindtradersspringboot.model.Category;
import com.pluralsight.northwindtradersspringboot.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Product> findByName (String name);
    List<Product> findByCategory(String category);
    List<Product> findByPrice(BigDecimal price);
}
