package com.infy.customerRewards.service;


import java.time.LocalDate;
import java.util.List;

import com.infy.customerRewards.dto.CustomerDTO;
import com.infy.customerRewards.dto.CustomerResponseDTO;
import com.infy.customerRewards.dto.RewardResponseDTO;
import com.infy.customerRewards.dto.SummaryResponseDTO;
import com.infy.customerRewards.dto.TransactionDTO;

public interface RewardService {

    CustomerResponseDTO createCustomer(CustomerDTO customerDTO);
    List<SummaryResponseDTO> getRewardSummary();
    RewardResponseDTO getRewardsForCustomer(Long customerId, LocalDate startDate, LocalDate endDate);
	List<TransactionDTO> getCustomerTransactions(Long customerId);

}
