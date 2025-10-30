package com.aryan.jpaTutorial.jpaTuts.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(
        name ="product_table",
        uniqueConstraints = {
                @UniqueConstraint(name = "sku_unique",columnNames = {"sku"}),
                @UniqueConstraint(name = "title_price_unique",columnNames = {"title_x","price"})

        },
        //Indexes are useful when we want to enhance a get Querries
        indexes = {
                @Index(name = "sku_index",columnList = "sku")


        }
)
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 25)
    private String sku;  //that is also another kind of id

    @Column(name = "title_x")
    private  String  title;

    private BigDecimal price;

    private   Integer quantity;

    @CreationTimestamp
    private LocalDateTime created_At;

    @UpdateTimestamp
    private  LocalDateTime updatedAt;

 }
