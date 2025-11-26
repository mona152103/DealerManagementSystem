package com.dealer.dealermanagementsystem.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dealer.dealermanagementsystem.model.Customer;
import com.dealer.dealermanagementsystem.model.Dealer;
import com.dealer.dealermanagementsystem.model.Review;
@Repository
public interface ReviewRepository extends JpaRepository<Review, Long>{
	List<Review> findByCustomer(Customer customer);

    List<Review> findByDealer(Dealer dealer);

}
