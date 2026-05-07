package com.example.delivery_system.Service;

import org.springframework.stereotype.Service;

import com.example.delivery_system.Entity.R_vendorEntity;
import com.example.delivery_system.Repository.R_vendorRepository;

@Service
public class R_vendorService {
    private R_vendorRepository r_vendorRepository;   

    public String getallR_vendors() {
        return r_vendorRepository.findAll().toString();
    }

    public String addR_vendor(R_vendorEntity r_vendor) {
        r_vendorRepository.save(r_vendor);
        return "R_vendor added successfully";
    }
    
    

}
