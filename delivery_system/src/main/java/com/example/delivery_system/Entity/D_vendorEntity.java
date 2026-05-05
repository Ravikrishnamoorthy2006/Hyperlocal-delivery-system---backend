package com.example.delivery_system.Entity;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class D_vendorEntity {
    private String v_name;
    private String v_email;
    private String v_Ph_no;
    private String v_Address;
    private String r_availability;

}
