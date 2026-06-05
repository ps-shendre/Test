package com.msedcl.main.transaction.dto;



import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class TransactionResponseDTO {
	private int transactionId;
	AccountResponseDTO accountResponseDTO;
	//CustomerResponseDTO customerResponseDTO;
	private String TransactionType;
	private double amount;
	private Date TransactionDate;

}
