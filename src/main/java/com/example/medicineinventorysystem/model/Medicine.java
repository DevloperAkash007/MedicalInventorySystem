package com.example.medicineinventorysystem.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name="medicine")
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
     
    @Column(name="name")
    private String name;

    @Column(name="manufacturer")
    private String manufacturer;

    @Column(name="quantity")
    private int quantity;

    @Column(name="price")
    private double price;

     
    @Column(name="expirydate")
    private LocalDate expiryDate;

    // Constructors
    public Medicine() {}

    public Medicine(String name, String manufacturer, int quantity, double price, LocalDate expiryDate) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.quantity = quantity;
        this.price = price;
        this.expiryDate = expiryDate;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }
}
