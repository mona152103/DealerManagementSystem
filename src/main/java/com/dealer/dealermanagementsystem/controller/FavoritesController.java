package com.dealer.dealermanagementsystem.controller;



import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dealer.dealermanagementsystem.dto.FavoriteRequest;
import com.dealer.dealermanagementsystem.model.Favorites;
import com.dealer.dealermanagementsystem.service.FavoriteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/favorites")
public class FavoritesController {

    private final FavoriteService favoriteService;

    public FavoritesController(FavoriteService favoriteService) {
        this.favoriteService = favoriteService;
    }

    // /favorites/add - accessed by normal user
    @PostMapping("/add")
    public ResponseEntity<Favorites> addFavorite(@Valid @RequestBody FavoriteRequest request) {
        Favorites favorite = favoriteService.addFavorite(request);
        return ResponseEntity.ok(favorite);
    }

    // /favorites/deleteByName?customerId=1&dealerName=abc
    @DeleteMapping("/deleteByName")
    public ResponseEntity<Void> deleteByName(@RequestParam Long customerId,
                                             @RequestParam String dealerName) {
        favoriteService.deleteByDealerName(customerId, dealerName);
        return ResponseEntity.noContent().build();
    }

    // /favorites/deleteByProductName?customerId=1&productName=X
    @DeleteMapping("/deleteByProductName")
    public ResponseEntity<Void> deleteByProductName(@RequestParam Long customerId,
                                                    @RequestParam String productName) {
        favoriteService.deleteByProductName(customerId, productName);
        return ResponseEntity.noContent().build();
    }

    // /favorites/updateByName
    @PutMapping("/updateByName")
    public ResponseEntity<Void> updateByName(@RequestParam Long customerId,
                                             @RequestParam String oldName,
                                             @RequestParam(required = false) String newName,
                                             @RequestParam(required = false) String newAddress,
                                             @RequestParam(required = false) String newContact) {
        favoriteService.updateByName(customerId, oldName, newName, newAddress, newContact);
        return ResponseEntity.noContent().build();
    }

    // /favorites/list?customerId=1
    @GetMapping("/list")
    public ResponseEntity<List<Favorites>> listAll(@RequestParam Long customerId) {
        return ResponseEntity.ok(favoriteService.listAll(customerId));
    }

    // /favorites/listByReason?customerId=1&reason=near
    @GetMapping("/listByReason")
    public ResponseEntity<List<Favorites>> listByReason(@RequestParam Long customerId,
                                                       @RequestParam String reason) {
        return ResponseEntity.ok(favoriteService.listByReason(customerId, reason));
    }

    // /favorites/byName?customerId=1&dealerName=xyz
    @GetMapping("/byName")
    public ResponseEntity<List<Favorites>> listByName(@RequestParam Long customerId,
                                                     @RequestParam String dealerName) {
        return ResponseEntity.ok(favoriteService.listByName(customerId, dealerName));
    }
}
