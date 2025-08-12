package com.Cybersoft.SpringBootJpaEx.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Table(name = "products")
@Entity(name = "Eproduct")
public class Product {
    @Id
    private long id;
    private String name;

    @Column(precision = 10, scale = 2) // Precision of 10 digits, 2 of which are after the decimal point
    private BigDecimal price;

    @ManyToOne
    @JoinColumn(name = "category_id", referencedColumnName = "id")
    private Category category;

    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    // Foreign key column in the products table

}
