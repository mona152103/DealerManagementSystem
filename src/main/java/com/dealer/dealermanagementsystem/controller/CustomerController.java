package com.dealer.dealermanagementsystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dealer.dealermanagementsystem.dao.CustomerRepository;
import com.dealer.dealermanagementsystem.model.Customer;

@RestController
	@RequestMapping("/customers")
	public class CustomerController {

	    private final CustomerRepository customerRepository;

	    public CustomerController(CustomerRepository customerRepository) {
	        this.customerRepository = customerRepository;
	    }

	    @GetMapping
	    public List<Customer> getAllCustomers() {
	        return customerRepository.findAll();
	    }

	    @GetMapping("/{id}")
	    public Customer getCustomerById(@PathVariable Long id) {
	        return customerRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Customer not found with id " + id));
	    }

	    @PostMapping
	    public Customer createCustomer(@RequestBody Customer customer) {
	        return customerRepository.save(customer);
	    }

	    @PutMapping("/{id}")
	    public Customer updateCustomer(@PathVariable Long id, @RequestBody Customer updatedCustomer) {
	        Customer customer = customerRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Customer not found with id " + id));

	        customer.setCustomerName(updatedCustomer.getCustomerName());
	        customer.setAddress(updatedCustomer.getAddress());
	        customer.setPassword(updatedCustomer.getPassword());

	        return customerRepository.save(customer);
	    }

	    @DeleteMapping("/{id}")
	    public String deleteCustomer(@PathVariable Long id) {
	        customerRepository.deleteById(id);
	        return "Customer with ID " + id + " deleted successfully!";
	    }
	}



