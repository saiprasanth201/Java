package com.example.productapi.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 120) private String title;
    @Column(nullable = false, precision = 12, scale = 2) private BigDecimal price;
    @Column(nullable = false, length = 1000) private String description;
    @Column(nullable = false, length = 80) private String category;
    @Column(length = 500) private String image;

    public Product() {}
    public Product(String title, BigDecimal price, String description, String category, String image) {
        this.title=title; this.price=price; this.description=description; this.category=category; this.image=image;
    }
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
    public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal price){this.price=price;}
    public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
    public String getCategory(){return category;} public void setCategory(String category){this.category=category;}
    public String getImage(){return image;} public void setImage(String image){this.image=image;}
}
