package com.dealer.dealermanagementsystem.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.math.BigDecimal;

import com.dealer.dealermanagementsystem.dao.DealerRepository;
import com.dealer.dealermanagementsystem.model.Dealer;

@RestController
@RequestMapping("/dealer")
public class DealerController {

    private final DealerRepository dealerRepository;

    public DealerController(DealerRepository dealerRepository) {
        this.dealerRepository = dealerRepository;
    }

    @GetMapping
    public List<Dealer> getAllDealers() {
        return dealerRepository.findAll();
    }

    @PostMapping
    public Dealer addDealer(@RequestBody Dealer dealer) {
        return dealerRepository.save(dealer);
    }

    @GetMapping("/{id}")
    public Dealer getDealerById(@PathVariable Long id) {
        return dealerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dealer not found"));
    }

    // Search by city
    @GetMapping("/search/location")
    public List<Dealer> searchByCity(@RequestParam String city) {
        return dealerRepository.findByCityIgnoreCase(city);
    }


    // Search by rating
    @GetMapping("/search/rating")
    public List<Dealer> searchByRating(@RequestParam double rating) {
        return dealerRepository.findByAverageRatingGreaterThanEqual(rating);
    }

    // Search blocked/unblocked
    @GetMapping("/search/blocked")
    public List<Dealer> searchByBlocked(@RequestParam boolean blocked) {
        return dealerRepository.findByBlocked(blocked);
    }

    // Admin block dealer
    @PutMapping("/block/{id}")
    public String blockDealer(@PathVariable Long id) {
        Dealer dealer = dealerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dealer not found"));
        dealer.setBlocked(true);
        dealerRepository.save(dealer);
        return "Dealer " + dealer.getDealerName() + " is now BLOCKED";
    }

    // Admin unblock dealer
    @PutMapping("/unblock/{id}")
    public String unblockDealer(@PathVariable Long id) {
        Dealer dealer = dealerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dealer not found"));
        dealer.setBlocked(false);
        dealerRepository.save(dealer);
        return "Dealer " + dealer.getDealerName() + " is now UNBLOCKED";
    }

    // Dealer login check
    @GetMapping("/login")
    public String dealerLogin(@RequestParam String dealerName) {
        Dealer dealer = dealerRepository.findByDealerName(dealerName);
        if (dealer == null) return "Dealer not found";
        if (dealer.isBlocked()) return "This dealer is BLOCKED";
        return "Login successful";
    }
}


//package com.dealer.dealermanagementsystem.controller;
//
//import java.util.List;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import com.dealer.dealermanagementsystem.dao.DealerRepository;
//import com.dealer.dealermanagementsystem.model.Dealer;
//
//@RestController
//@RequestMapping("/dealer")
//public class DealerController {
//
//    private final DealerRepository dealerRepository;
//
//    public DealerController(DealerRepository dealerRepository) {
//        this.dealerRepository = dealerRepository;
//    }
//
//    @GetMapping
//    public List<Dealer> getAllDealers() {
//        return dealerRepository.findAll();
//    }
//
//    @PostMapping
//    public Dealer addDealer(@RequestBody Dealer dealer) {
//        return dealerRepository.save(dealer);
//    }
//
//    @GetMapping("/{id}")
//    public Dealer getDealerById(@PathVariable Long id) {
//        return dealerRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Dealer not found"));
//    }
//
//    @GetMapping("/search/location")
//    public List<Dealer> searchByLocation(@RequestParam String location) {
//        return dealerRepository.findByCity(location);
//    }
//
//    @GetMapping("/search/rating")
//    public List<Dealer> searchByRating(@RequestParam double rating) {
//        return dealerRepository.findByAverageRatingGreaterThanEqual(rating);
//    }
//
//    @GetMapping("/search/blocked")
//    public List<Dealer> searchBlockedDealers(@RequestParam boolean blocked) {
//        return dealerRepository.findByBlocked(blocked);
//    }
//
//    @PutMapping("/block/{id}")
//    public ResponseEntity<String> blockDealer(@PathVariable Long id) {
//        Dealer dealer = dealerRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Dealer not found"));
//
//        dealer.setBlocked(true);
//        dealerRepository.save(dealer);
//
//        return ResponseEntity.ok("Dealer with ID " + id + " has been blocked");
//    }
//
//    @PutMapping("/unblock/{id}")
//    public ResponseEntity<String> unblockDealer(@PathVariable Long id) {
//        Dealer dealer = dealerRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Dealer not found"));
//
//        dealer.setBlocked(false);
//        dealerRepository.save(dealer);
//
//        return ResponseEntity.ok("Dealer with ID " + id + " has been unblocked");
//    }
//
//    @PostMapping("/login")
//    public ResponseEntity<String> dealerLogin(@RequestParam String dealerName) {
//        Dealer dealer = dealerRepository.findByDealerName(dealerName);
//
//        if (dealer == null) {
//            return ResponseEntity.status(404).body("Dealer not found");
//        }
//
//        if (dealer.isBlocked()) {
//            return ResponseEntity.ok("Dealer is blocked");
//        }
//
//        return ResponseEntity.ok("Login successful");
//    }
//}
