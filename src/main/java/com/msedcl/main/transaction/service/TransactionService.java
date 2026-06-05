package com.msedcl.main.transaction.service;

import java.util.List;

import com.msedcl.main.transaction.dto.BalanceUpdateRequestDTO;
import com.msedcl.main.transaction.dto.TransactionRequestDTO;
import com.msedcl.main.transaction.dto.TransactionResponseDTO;

public interface TransactionService {

	TransactionResponseDTO createNewTransaction(TransactionRequestDTO dto);

	List<TransactionResponseDTO> getTransactionByAccountId(int accountId);

	TransactionResponseDTO Deposit (TransactionRequestDTO transactionRequestDTO);
	
	TransactionResponseDTO Withdrow (TransactionRequestDTO transactionRequestDTO);

	TransactionResponseDTO Deposit(TransactionRequestDTO transactionRequestDTO, String transactionType);

}
