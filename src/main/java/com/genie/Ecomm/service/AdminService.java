package com.genie.Ecomm.service;

import com.genie.Ecomm.model.Admin;

import com.genie.Ecomm.repo.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    @Autowired
    AdminRepository adminRepository;

    public Admin registerAdmin(Admin admin) {
        try
        {
            Admin newAdmin = adminRepository.save(admin);
            System.out.println("Admin Added to database");
            return newAdmin;
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return null;
    }

    public Admin loginAdmin(String email, String password) {
        //check if user is there or not
        Admin admin = adminRepository.findByEmail(email);
        if(admin!=null && admin.getPassword().equals(password))
        {
            System.out.println("Admin was login ");
            return admin;
        }

        System.out.println("Admin not login ");
        return null;// invalid credentials
    }

    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }
}
