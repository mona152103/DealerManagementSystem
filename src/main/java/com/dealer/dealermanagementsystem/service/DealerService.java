package com.dealer.dealermanagementsystem.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.dealer.dealermanagementsystem.dao.DealerRepository;
import com.dealer.dealermanagementsystem.dao.FavoriteRepository;
import com.dealer.dealermanagementsystem.dto.DealerRequest;
import com.dealer.dealermanagementsystem.dto.DealerSearchRequest;
import com.dealer.dealermanagementsystem.exception.ResourceNotFoundException;
import com.dealer.dealermanagementsystem.model.Dealer;

import jakarta.transaction.Transactional;

@Service
public class DealerService {

    private final DealerRepository dealerRepository;
    private final FavoriteRepository favoriteRepository;

    public DealerService(DealerRepository dealerRepository,
                         FavoriteRepository favoriteRepository) {
        this.dealerRepository = dealerRepository;
        this.favoriteRepository = favoriteRepository;
    }

    // Example implementation - adjust to your logic
    public List<Dealer> searchDealers(DealerSearchRequest request) {
        // You probably already have some query in your DealerRepository like:
        // List<Dealer> findByCityAndStateAndBlockedFalseOrderByAverageRatingDesc(...)
        // Use that here. For now, simple findAll:
        List<Dealer> all = dealerRepository.findAll();

        // you can filter by city/state/minRating in Java if needed
        return all.stream()
                .filter(d -> !d.isBlocked())
                .filter(d -> request.getCity() == null || d.getCity().equalsIgnoreCase(request.getCity()))
                .filter(d -> request.getState() == null || d.getState().equalsIgnoreCase(request.getState()))
                .filter(d -> request.getMinRating() == null
                        || (d.getAverageRating() != null
                        && d.getAverageRating().doubleValue() >= request.getMinRating()))
                .toList();
    }

    public Dealer blockDealer(Long dealerId) {
        Dealer dealer = getDealer(dealerId);
        dealer.setBlocked(true);
        return dealerRepository.save(dealer);
    }

    public Dealer unblockDealer(Long dealerId) {
        Dealer dealer = getDealer(dealerId);
        dealer.setBlocked(false);
        return dealerRepository.save(dealer);
    }

    public Dealer getDealer(Long dealerId) {
        return dealerRepository.findById(dealerId)
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found"));
    }

    // 🔴 This is what controller is calling
    @Transactional
    public void deleteDealerAndFavorites(Long dealerId) {
        Dealer dealer = dealerRepository.findById(dealerId)
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found"));

        // 1) delete all favorites that reference this dealer
        favoriteRepository.deleteByDealer(dealer);

        // 2) delete dealer itself
        dealerRepository.delete(dealer);
    }
    @Transactional
    public Dealer createDealer(DealerRequest request) {
        Dealer dealer = new Dealer();

        dealer.setDealerName(request.getDealerName());
        dealer.setAddress(request.getAddress());
        dealer.setCity(request.getCity());
        dealer.setState(request.getState());
        dealer.setCompanyName(request.getCompanyName());
        dealer.setProductName(request.getProductName());

        dealer.setBlocked(false); // new dealers are active

        if (request.getAverageRating() != null) {
            dealer.setAverageRating(BigDecimal.valueOf(request.getAverageRating()));
        } else {
            dealer.setAverageRating(BigDecimal.ZERO);
        }

        if (request.getTotalRatings() != null) {
            dealer.setTotalRatings(request.getTotalRatings());
        } else {
            dealer.setTotalRatings(0);
        }

        return dealerRepository.save(dealer);
    }
}
