package com.dealer.dealermanagementsystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import com.dealer.dealermanagementsystem.model.Customer;  // ✅ IMPORTANT
import com.dealer.dealermanagementsystem.model.Dealer;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "favorites",
uniqueConstraints = @UniqueConstraint(columnNames = {"customer_id", "dealer_id"}))
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Favorites {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 @ManyToOne(fetch = FetchType.LAZY)
 @JoinColumn(name = "customer_id", nullable = false)
 private Customer customer;

 @ManyToOne(fetch = FetchType.LAZY)
 @JoinColumn(name = "dealer_id", nullable = false)
 private Dealer dealer;

 private String reason;
        public Favorites() {
			super();
			// TODO Auto-generated constructor stub
		}

		public Favorites(Long id, Customer customer, Dealer dealer, String reason) {
			super();
			this.id = id;
			this.customer = customer;
			this.dealer = dealer;
			this.reason = reason;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public Customer getCustomer() {
			return customer;
		}

		public void setCustomer(Customer customer) {
			this.customer = customer;
		}

		public Dealer getDealer() {
			return dealer;
		}

		public void setDealer(Dealer dealer) {
			this.dealer = dealer;
		}

		public String getReason() {
			return reason;
		}

		public void setReason(String reason) {
			this.reason = reason;
		}

		@Override
		public String toString() {
			return "Favorites [id=" + id + ", customer=" + customer + ", dealer=" + dealer + ", reason=" + reason + "]";
		}

}
