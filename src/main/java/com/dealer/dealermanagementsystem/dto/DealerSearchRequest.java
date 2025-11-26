package com.dealer.dealermanagementsystem.dto;

public class DealerSearchRequest {
	 private String city;
	    private String state;
	    private Double minRating; // filter by rating

	    private String productName;

		public String getCity() {
			return city;
		}

		public void setCity(String city) {
			this.city = city;
		}

		public String getState() {
			return state;
		}

		public void setState(String state) {
			this.state = state;
		}

		public Double getMinRating() {
			return minRating;
		}

		public void setMinRating(Double minRating) {
			this.minRating = minRating;
		}

		public String getProductName() {
			return productName;
		}

		public void setProductName(String productName) {
			this.productName = productName;
		}
		

}
