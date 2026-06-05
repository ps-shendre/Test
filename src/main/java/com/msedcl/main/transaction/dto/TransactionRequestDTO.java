package com.msedcl.main.transaction.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionRequestDTO {
	@Positive(message = "AccountId caanot negative")
	private int accountId;
	@NotNull(message = "Amount caanot be null")
	@Positive(message = "Amount is  greater than ZERO")
	private double amount;

}
