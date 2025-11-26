package com.dealer.dealermanagementsystem.dto;

import jakarta.validation.constraints.NotNull;

public class FavoriteRequest {

    @NotNull
    private Long customerId;

    @NotNull
    private Long dealerId;

    private String reason;

	public Long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	public Long getDealerId() {
		return dealerId;
	}

	public void setDealerId(Long dealerId) {
		this.dealerId = dealerId;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

}
