package com.aryan.jpaTutorial.jpaTuts.repositories;

import com.aryan.jpaTutorial.jpaTuts.entities.ProductEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity,Long> {

    List<ProductEntity> findByTitleContainingIgnoreCase(String title, Pageable pageable);


    List<ProductEntity> findByTitle(String title, Pageable pageable);

      List<ProductEntity> findBy(Sort sort);

    List<ProductEntity> findByTitle(String title);

    List<ProductEntity> findByOrderByPrice();


    List<ProductEntity> findByQuantityAndPrice(int quantity , BigDecimal price);

    List<ProductEntity> findByQuantityGreaterThanOrPriceLessThan (int quantity , BigDecimal price);
}
