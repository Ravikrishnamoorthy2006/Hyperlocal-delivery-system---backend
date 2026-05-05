package com.example.delivery_system.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.delivery_system.Entity.R_vendorEntity;
import com.example.delivery_system.Service.R_vendorService;

@RestController

public class R_vendorController {
    private R_vendorService r_vendorService;
    ///fill the code
    /// add methods for CRUD operations on R_vendorEntity for post and get;
    /// write controller logic for getallR_vendors and addR_vendor methods
    /// here when rider entity ri_status is yes then the d_vendor gives product to rider and rider delivers the product to r_vendor if no the process wont'occur;
    /// give code accordingly;
     @GetMapping("/r_vendors")
    public String getallR_vendors() {
        return r_vendorService.getallR_vendors();
    }
    @PostMapping("/r_vendors")
    public String addR_vendor(R_vendorEntity r_vendor) {
        return r_vendorService.addR_vendor(r_vendor);
    }

}
