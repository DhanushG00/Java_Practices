package com.wipro.customersecurity.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.wipro.customersecurity.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    List<Customer> findByName(String name);

    @Query("SELECT c FROM Customer c WHERE c.email LIKE %:email%")
    List<Customer> searchByEmail(String email);
}