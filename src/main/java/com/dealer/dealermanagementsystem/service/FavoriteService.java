package com.dealer.dealermanagementsystem.service;



import java.util.List;

import org.springframework.stereotype.Service;

import com.dealer.dealermanagementsystem.dao.CustomerRepository;
import com.dealer.dealermanagementsystem.dao.DealerRepository;
import com.dealer.dealermanagementsystem.dao.FavoriteRepository;
import com.dealer.dealermanagementsystem.dto.FavoriteRequest;
import com.dealer.dealermanagementsystem.exception.ResourceNotFoundException;
import com.dealer.dealermanagementsystem.model.Customer;
import com.dealer.dealermanagementsystem.model.Dealer;
import com.dealer.dealermanagementsystem.model.Favorites;

import jakarta.transaction.Transactional;

@Service
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final CustomerRepository customerRepository;
    private final DealerRepository dealerRepository;

    public FavoriteService(FavoriteRepository favoriteRepository,
                           CustomerRepository customerRepository,
                           DealerRepository dealerRepository) {
        this.favoriteRepository = favoriteRepository;
        this.customerRepository = customerRepository;
        this.dealerRepository = dealerRepository;
    }

    @Transactional
    public Favorites addFavorite(FavoriteRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        Dealer dealer = dealerRepository.findById(request.getDealerId())
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found"));

        /*favoriteRepository.findByCustomerAndDealer(customer, dealer)
                .ifPresent(f -> {
                    throw new DuplicateResourceException("Dealer already in favorites");
                });*/

        Favorites favorite = new Favorites();
        favorite.setCustomer(customer);
        favorite.setDealer(dealer);
        favorite.setReason(request.getReason());
        return favoriteRepository.save(favorite);
    }

    @Transactional
    public void deleteByDealerName(Long customerId, String dealerName) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        List<Favorites> favorites = favoriteRepository
                .findByCustomerAndDealer_DealerNameContainingIgnoreCase(customer, dealerName);

        if (favorites.isEmpty()) {
            throw new ResourceNotFoundException("No favorite dealer found with given name");
        }

        favoriteRepository.deleteAll(favorites);
    }

    @Transactional
    public void deleteByProductName(Long customerId, String productName) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        List<Favorites> favorites = favoriteRepository
                .findByCustomerAndDealer_ProductName(customer, productName);

        if (favorites.isEmpty()) {
            throw new ResourceNotFoundException("No favorite dealers found for this product");
        }

        favoriteRepository.deleteAll(favorites);
    }

    @Transactional
    public void updateByName(Long customerId, String oldName,
                             String newName, String newAddress, String newContact) {
        // For simplicity, contact is part of address or ignored
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        List<Favorites> favorites = favoriteRepository
                .findByCustomerAndDealer_DealerNameContainingIgnoreCase(customer, oldName);

        if (favorites.isEmpty()) {
            throw new ResourceNotFoundException("Favorite dealer not found with name " + oldName);
        }

        for (Favorites fav : favorites) {
            Dealer dealer = fav.getDealer();
            if (newName != null && !newName.isBlank()) {
                dealer.setDealerName(newName);
            }
            if (newAddress != null && !newAddress.isBlank()) {
                dealer.setAddress(newAddress);
            }
            // newContact can be ignored or you may have a contact field
            dealerRepository.save(dealer);
        }
    }

    public List<Favorites> listAll(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        return favoriteRepository.findByCustomer(customer);
    }

    public List<Favorites> listByReason(Long customerId, String reason) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        return favoriteRepository.findByCustomerAndReasonContainingIgnoreCase(customer, reason);
    }

    public List<Favorites> listByName(Long customerId, String dealerName) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        return favoriteRepository.findByCustomerAndDealer_DealerNameContainingIgnoreCase(customer, dealerName);
    }
}
