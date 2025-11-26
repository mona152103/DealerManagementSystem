package com.dealer.dealermanagementsystem.dao;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.dealer.dealermanagementsystem.model.Dealer;

@Repository
//public interface DealerRepository extends JpaRepository<Dealer, Long> {
//
//    List<Dealer> findByCity(String city);
public interface DealerRepository extends JpaRepository<Dealer, Long> {
    List<Dealer> findByCityIgnoreCase(String city);


    List<Dealer> findByAverageRatingGreaterThanEqual(double rating);

    List<Dealer> findByBlocked(boolean blocked);

    Dealer findByDealerName(String dealerName);
}



//package com.dealer.dealermanagementsystem.dao;
//
//import java.util.List;
//import java.util.Optional;  
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import com.dealer.dealermanagementsystem.model.Dealer;
//
//@Repository
//public interface DealerRepository extends JpaRepository<Dealer, Long> {
//
//    // find one dealer by exact name
////    Dealer findByDealerName(String dealerName);   // ✅ correct signature
////
////    // optional extra methods if you need them:
////    List<Dealer> findByCityAndBlockedFalse(String city);
////
////    List<Dealer> findByCityAndAverageRatingGreaterThanEqualAndBlockedFalse(
////            String city, Double averageRating);
//    List<Dealer> findByCity(String city);

//    List<Dealer> findByAverageRatingGreaterThanEqual(double rating);
//
//    List<Dealer> findByBlocked(boolean blocked);
//
//   
//	Dealer findByDealerName(String dealerName);
//
//}
