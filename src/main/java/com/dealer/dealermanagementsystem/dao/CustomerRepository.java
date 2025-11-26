package com.dealer.dealermanagementsystem.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dealer.dealermanagementsystem.model.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    // no extra code needed
}
