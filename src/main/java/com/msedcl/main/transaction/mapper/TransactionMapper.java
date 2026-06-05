package com.msedcl.main.transaction.mapper;

import com.msedcl.main.transaction.dto.AccountResponseDTO;
import com.msedcl.main.transaction.dto.CustomerResponseDTO;
import com.msedcl.main.transaction.dto.TransactionRequestDTO;
import com.msedcl.main.transaction.dto.TransactionResponseDTO;
import com.msedcl.main.transaction.entity.Transaction;

public class TransactionMapper {
	public static Transaction toEntity(TransactionRequestDTO dto) {
		Transaction transaction = new Transaction();
		transaction.setAccountId(dto.getAccountId());
		transaction.setAmount(dto.getAmount());
		return transaction;

	}

	public static TransactionResponseDTO toDTO(Transaction transaction, AccountResponseDTO accountResponseDTO)
			//CustomerResponseDTO customerResponseDTO) 
	{
		TransactionResponseDTO transactionResponseDTO = new TransactionResponseDTO();
		transactionResponseDTO.setTransactionId(transaction.getTransactionId());
		transactionResponseDTO.setTransactionType(transaction.getTransactionType());
		transactionResponseDTO.setAmount(transaction.getAmount());
		transactionResponseDTO.setTransactionDate(transaction.getTransactionDate());
		transactionResponseDTO.setAccountResponseDTO(accountResponseDTO);
		//transactionResponseDTO.setCustomerResponseDTO(customerResponseDTO);
		return transactionResponseDTO;

	}
}
