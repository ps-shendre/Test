package com.msedcl.main.transaction.dto;

import org.springframework.format.annotation.NumberFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BalanceUpdateRequestDTO {

	@NumberFormat
	private int accountId;
	@NotEmpty(message = "Amount cannot be empty ")
	@Positive(message = "Amount must be non zero")
	private Double amount;

	@NotBlank(message = "Transaction type cannot be null")
	
	private String transactionType;

}
