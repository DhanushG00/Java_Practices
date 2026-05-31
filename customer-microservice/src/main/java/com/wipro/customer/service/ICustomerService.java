package com.wipro.customer.service;

import java.util.List;
import java.util.Optional;

import com.wipro.customer.entity.Customer;

public interface ICustomerService {
	
	public Customer insert(Customer c);
	public List<Customer> getAll();
	public Optional<Customer> getById(Long id);
	public void delete(Long id);

}
