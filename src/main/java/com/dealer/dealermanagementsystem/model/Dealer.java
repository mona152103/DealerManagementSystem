package com.dealer.dealermanagementsystem.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "dealer")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Dealer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long dealerId;

    @Column(nullable = false)
    private String dealerName;

    private String address;
    private String city;
    private String state;
    private String companyName;
    private String productName;

    @Column(nullable = false)
    private boolean blocked = false;

    @Column(precision = 3, scale = 2)
    private BigDecimal averageRating = BigDecimal.ZERO;

    private Integer totalRatings = 0;

    public Dealer() {}

    public Dealer(Long dealerId, String dealerName, String address, String city, String state,
                  String companyName, String productName, boolean blocked, BigDecimal averageRating,
                  Integer totalRatings) {
        this.dealerId = dealerId;
        this.dealerName = dealerName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.companyName = companyName;
        this.productName = productName;
        this.blocked = blocked;
        this.averageRating = averageRating;
        this.totalRatings = totalRatings;
    }

    // Getters & Setters
    public Long getDealerId() { return dealerId; }
    public void setDealerId(Long dealerId) { this.dealerId = dealerId; }

    public String getDealerName() { return dealerName; }
    public void setDealerName(String dealerName) { this.dealerName = dealerName; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public boolean isBlocked() { return blocked; }
    public void setBlocked(boolean blocked) { this.blocked = blocked; }

    public BigDecimal getAverageRating() { return averageRating; }
    public void setAverageRating(BigDecimal averageRating) { this.averageRating = averageRating; }

    public Integer getTotalRatings() { return totalRatings; }
    public void setTotalRatings(Integer totalRatings) { this.totalRatings = totalRatings; }
}


//package com.dealer.dealermanagementsystem.model;
//
//import java.math.BigDecimal;
//
//import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;
//
//@Entity
//@Table(name = "dealer")
//@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
//public class Dealer {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long dealerId;
//
//    @Column(nullable = false)
//    private String dealerName;
//
//    @Column(nullable = false)
//    private String address;
//
//    @Column(nullable = false)
//    private String contact;
//
//    private String city;
//    private String state;
//    private String companyName;
//    private String productName;
//
//    @Column(nullable = false)
//    private boolean blocked = false;
//
//    @Column(precision = 3, scale = 2)
//    private BigDecimal averageRating = BigDecimal.ZERO;
//
//
//    private Integer totalRatings = 0;
//
//    
//
//	public Dealer() {
//		super();
//		// TODO Auto-generated constructor stub
//	}
//
//	public Dealer(Long dealerId, String dealerName, String address, String city, String state, String companyName,
//			String productName, boolean blocked, BigDecimal averageRating, Integer totalRatings) {
//		super();
//		this.dealerId = dealerId;
//		this.dealerName = dealerName;
//		this.address = address;
//		this.city = city;
//		this.state = state;
//		this.companyName = companyName;
//		this.productName = productName;
//		this.blocked = blocked;
//		this.averageRating = averageRating;
//		this.totalRatings = totalRatings;
//	}
//
//	public Long getDealerId() {
//		return dealerId;
//	}
//
//	public void setDealerId(Long dealerId) {
//		this.dealerId = dealerId;
//	}
//
//	public String getDealerName() {
//		return dealerName;
//	}
//
//	public void setDealerName(String dealerName) {
//		this.dealerName = dealerName;
//	}
//
//	public String getAddress() {
//		return address;
//	}
//
//	public void setAddress(String address) {
//		this.address = address;
//	}
//
//	public String getCity() {
//		return city;
//	}
//
//	public void setCity(String city) {
//		this.city = city;
//	}
//
//	public String getState() {
//		return state;
//	}
//
//	public void setState(String state) {
//		this.state = state;
//	}
//
//	public String getCompanyName() {
//		return companyName;
//	}
//
//	public void setCompanyName(String companyName) {
//		this.companyName = companyName;
//	}
//
//	public String getProductName() {
//		return productName;
//	}
//
//	public void setProductName(String productName) {
//		this.productName = productName;
//	}
//
//	public boolean isBlocked() {
//		return blocked;
//	}
//
//	public void setBlocked(boolean blocked) {
//		this.blocked = blocked;
//	}
//
//	public BigDecimal getAverageRating() {
//		return averageRating;
//	}
//
//	public void setAverageRating(BigDecimal averageRating) {
//		this.averageRating = averageRating;
//	}
//
//	public Integer getTotalRatings() {
//		return totalRatings;
//	}
//
//	public void setTotalRatings(Integer totalRatings) {
//		this.totalRatings = totalRatings;
//	}
//
//	@Override
//	public String toString() {
//		return "Dealer [dealerId=" + dealerId + ", dealerName=" + dealerName + ", address=" + address + ", city=" + city
//				+ ", state=" + state + ", companyName=" + companyName + ", productName=" + productName + ", blocked="
//				+ blocked + ", averageRating=" + averageRating + ", totalRatings=" + totalRatings + "]";
//	}
//
//    
//}
