package com.infy.customerRewards.dto;

import java.util.List;
import java.util.Map;

import lombok.Data;

@Data
public class RewardResponseDTO {
	private Long customerId;
	private String custName;
	private String phoneNo;
	private Map<String, Integer> monthlyRewards;
	private Integer totalRewards;
	private List<TransactionDTO> transactions;
	private Map<String, String> timeFrame;
	public Map<String, Integer> getMonthlyRewards() {
		return monthlyRewards;
	}
	public void setMonthlyRewards(Map<String, Integer> monthlyRewards) {
		this.monthlyRewards = monthlyRewards;
	}
	public Integer getTotalRewards() {
		return totalRewards;
	}
	public void setTotalRewards(Integer totalRewards) {
		this.totalRewards = totalRewards;
	}
	public List<TransactionDTO> getTransactions() {
		return transactions;
	}
	public void setTransactions(List<TransactionDTO> transactions) {
		this.transactions = transactions;
	}
	public Map<String, String> getTimeFrame() {
		return timeFrame;
	}
	public void setTimeFrame(Map<String, String> timeFrame) {
		this.timeFrame = timeFrame;
	}
	public Long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}
	public String getCustName() {
		return custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
	
	
}
