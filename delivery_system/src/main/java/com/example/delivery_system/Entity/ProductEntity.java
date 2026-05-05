package com.example.delivery_system.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
// This class represents the Product entity in the delivery system. It contains fields for product ID, name, quantity, and status.
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Long p_id; 
    private String p_name;
    private int p_quantity; 
    private String p_status; 
}
