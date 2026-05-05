package com.example.delivery_system.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class R_vendorEntity {
    
    private String r_name;
    private String r_phno;
    private String r_email;
    private String r_address;
    private String status;


}
