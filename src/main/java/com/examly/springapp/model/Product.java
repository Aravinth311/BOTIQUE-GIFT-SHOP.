package com.examly.springapp.model;

import java.util.List;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    private String productName;
    private String description;

  
    @OneToMany(mappedBy = "product")
    @JsonIgnore
    private List<StockEntry> stockEntries;

    @OneToMany(mappedBy = "product")
    @JsonIgnore
    private List<StockMovement> movements;
    @ManyToOne
@JsonBackReference
@JoinColumn(name = "category_category_id", nullable = false) // optional, ensures FK NOT NULL
private Category category;


    // Getters and Setters
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public List<StockEntry> getStockEntries() { return stockEntries; }
    public void setStockEntries(List<StockEntry> stockEntries) { this.stockEntries = stockEntries; }

    public List<StockMovement> getMovements() { return movements; }
    public void setMovements(List<StockMovement> movements) { this.movements = movements; }
}
