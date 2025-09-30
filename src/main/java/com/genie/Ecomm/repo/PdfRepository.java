package com.genie.Ecomm.repo;

import com.genie.Ecomm.model.Orders;
import com.genie.Ecomm.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PdfRepository extends JpaRepository<Orders,Long> {

    List<Orders> findByUser(User user);


}
