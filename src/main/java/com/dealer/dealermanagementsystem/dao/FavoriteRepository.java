package com.dealer.dealermanagementsystem.dao;

import java.util.List;
import java.util.Optional; // ✅ IMPORTANT: java.util.Optional

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dealer.dealermanagementsystem.model.Favorites;
import com.dealer.dealermanagementsystem.model.Customer;
import com.dealer.dealermanagementsystem.model.Dealer;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorites, Long> {

    // used when adding favorite to check duplicates
    Optional<Favorites> findByCustomerAndDealer(Customer customer, Dealer dealer);

    List<Favorites> findByCustomer(Customer customer);

    List<Favorites> findByCustomerAndReasonContainingIgnoreCase(Customer customer, String reason);

    List<Favorites> findByCustomerAndDealer_DealerNameContainingIgnoreCase(Customer customer, String dealerName);

    List<Favorites> findByCustomerAndDealer_ProductName(Customer customer, String productName);
    void deleteByDealer(Dealer dealer);
}
