package com.example.delivery_system.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.delivery_system.Entity.R_vendorEntity;
import com.example.delivery_system.Service.R_vendorService;

@RestController

public class R_vendorController {
    private R_vendorService r_vendorService;
     @GetMapping("/r_vendors")
    public String getallR_vendors() {
        return r_vendorService.getallR_vendors();
    }
    @PostMapping("/r_vendors")
    public String addR_vendor(R_vendorEntity r_vendor) {
        return r_vendorService.addR_vendor(r_vendor);
    }

}
