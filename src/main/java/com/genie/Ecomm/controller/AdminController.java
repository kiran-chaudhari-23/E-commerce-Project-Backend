package com.genie.Ecomm.controller;

import com.genie.Ecomm.model.Admin;
import com.genie.Ecomm.model.Product;
import com.genie.Ecomm.service.AdminService;
import com.genie.Ecomm.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@CrossOrigin("*")

public class AdminController {
    @Autowired
    private AdminService adminService;

    @Autowired
    private ProductService productService;

    @GetMapping
    public List<Admin> getAllAdmins()
    {
        return adminService.getAllAdmins();
    }

    @PostMapping("/register")
    public Admin registerAdmin(@RequestBody Admin admin)
    {
        return adminService.registerAdmin(admin);
    }


    @PostMapping("/login")
    public Admin loginAdmin(@RequestBody Admin admin)
    {
        return adminService.loginAdmin(admin.getEmail(),admin.getPassword());
    }

    //He product service madhe jain

    @PostMapping("/addProduct")
    public Product addProduct(@RequestBody Product product)
    {
        return productService.addProduct(product);
    }

}
