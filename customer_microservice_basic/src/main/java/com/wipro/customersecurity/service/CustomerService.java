package com.wipro.customersecurity.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.wipro.customersecurity.entity.Customer;
import com.wipro.customersecurity.repository.CustomerRepository;

@Service
public class CustomerService implements ICustomerService {

    @Autowired
    private CustomerRepository repo;

    @Override
    public Customer insert(Customer c) {
        return repo.save(c);
    }

    @Override
    public List<Customer> getAll() {
        return repo.findAll();
    }

    @Override
    public Optional<Customer> getById(Long id) {
        return repo.findById(id);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}