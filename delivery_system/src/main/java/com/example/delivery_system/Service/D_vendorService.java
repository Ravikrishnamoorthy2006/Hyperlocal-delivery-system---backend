package com.example.delivery_system.Service;

import org.springframework.stereotype.Service;

import com.example.delivery_system.Entity.D_vendorEntity;
import com.example.delivery_system.Repository.D_vendorRepository;

@Service
public class D_vendorService {
    private D_vendorRepository d_vendorRepository;
    ///fill the code
    /// add methods for CRUD operations on D_vendorEntity
    //write service logic for getallD_vendors and addD_vendor methods
    public String addD_vendor(D_vendorEntity d_vendor) {
        d_vendorRepository.save(d_vendor);
        return "D_vendor added successfully";
    }
    public String getallD_vendors() {
        return d_vendorRepository.findAll().toString();
    }
    
}
