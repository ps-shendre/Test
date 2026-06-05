package com.msedcl.main.transaction.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.msedcl.main.transaction.client.AccountRESTClient;
import com.msedcl.main.transaction.dto.AccountResponseDTO;
import com.msedcl.main.transaction.dto.BalanceUpdateRequestDTO;
import com.msedcl.main.transaction.dto.TransactionRequestDTO;
import com.msedcl.main.transaction.dto.TransactionResponseDTO;
import com.msedcl.main.transaction.entity.Transaction;
import com.msedcl.main.transaction.mapper.TransactionMapper;
import com.msedcl.main.transaction.repository.TransactionRepository;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@AllArgsConstructor
public class TransactionServiceImpl implements TransactionService {

	private final AccountRESTClient accountRESTClient;
	private final TransactionRepository transactionRepository;

	@Override
	public TransactionResponseDTO createNewTransaction(TransactionRequestDTO dto) {
		AccountResponseDTO accountResponseDTO = accountRESTClient.getAccountByAccountId(dto.getAccountId());
		Transaction transaction = TransactionMapper.toEntity(dto);
		transaction.setTransactionDate(new Date());
		transaction.setTransactionType("Deposit");

		transactionRepository.save(transaction);
		return TransactionMapper.toDTO(transaction, accountResponseDTO);

		// return
		// TransactionMapper.toDTO(transactionRepository.save(TransactionMapper.toEntity(dto)
		// ), accountResponseDTO);
	}

	@Override
	public List<TransactionResponseDTO> getTransactionByAccountId(int accountId) {
		AccountResponseDTO accountResponseDTO = accountRESTClient.getAccountByAccountId(accountId);

		List<Transaction> TransactionList = transactionRepository.findByAccountId(accountId);
		List<TransactionResponseDTO> accountResponseList = new ArrayList<>();
		for (Transaction transaction : TransactionList) {
			accountResponseList.add(TransactionMapper.toDTO(transaction, accountResponseDTO));

		}

		return accountResponseList;
	}

	@Override
	public TransactionResponseDTO Deposit(TransactionRequestDTO transactionRequestDTO,String transactionType) {
		AccountResponseDTO accountResponseDTO = accountRESTClient.getAccountByAccountId(transactionRequestDTO.getAccountId());
		BalanceUpdateRequestDTO balanceUpdateRequestDTO = new BalanceUpdateRequestDTO();
		balanceUpdateRequestDTO.setAccountId(transactionRequestDTO.getAccountId());
		balanceUpdateRequestDTO.setAmount(transactionRequestDTO.getAmount());
		balanceUpdateRequestDTO.setTransactionType(transactionType);
		accountRESTClient.updateBalance(balanceUpdateRequestDTO);
		
		
		Transaction transaction = TransactionMapper.toEntity(transactionRequestDTO);
		transaction.setTransactionDate(new Date());
		transaction.setTransactionType(transactionType);

		transactionRepository.save(transaction);
		return TransactionMapper.toDTO(transaction, accountResponseDTO);
		
		
	}

	@Override
	public TransactionResponseDTO Withdrow(TransactionRequestDTO transactionRequestDTO) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public TransactionResponseDTO Deposit(TransactionRequestDTO transactionRequestDTO) {
		// TODO Auto-generated method stub
		return null;
	}


}
