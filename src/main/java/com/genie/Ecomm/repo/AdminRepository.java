package com.genie.Ecomm.repo;

import com.genie.Ecomm.model.Admin;
import com.genie.Ecomm.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin,Long> {
    Admin findByEmail(String email);

}
