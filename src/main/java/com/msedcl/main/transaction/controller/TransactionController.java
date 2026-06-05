package com.msedcl.main.transaction.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.msedcl.main.transaction.common.ApiResponse;
import com.msedcl.main.transaction.dto.BalanceUpdateRequestDTO;
import com.msedcl.main.transaction.dto.TransactionContactDTO;
import com.msedcl.main.transaction.dto.TransactionRequestDTO;
import com.msedcl.main.transaction.dto.TransactionResponseDTO;
import com.msedcl.main.transaction.service.TransactionService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequestMapping("/transactionapi")
@Validated
//@AllArgsConstructor
public class TransactionController {

	private TransactionService transactionService;
	private TransactionContactDTO transactionContactDTO;
	@Value("${build.version}")
	private String buildVersion;

	public TransactionController(TransactionService transactionService, TransactionContactDTO transactionContactDTO) {
		super();
		this.transactionService = transactionService;
		this.transactionContactDTO = transactionContactDTO;
	}

	@GetMapping("transaction-Contact")
	public ResponseEntity<TransactionContactDTO> printTrandsactionConatctDetails() {
		return ResponseEntity.status(HttpStatus.OK).body(transactionContactDTO);
	}

	@GetMapping("build-version")
	public ResponseEntity<String> printVersion() {
		return ResponseEntity.status(HttpStatus.OK).body(buildVersion);

	}

	@PostMapping("/transactions")
	public ResponseEntity<ApiResponse<TransactionResponseDTO>> createNewTransaction(
			@Valid @RequestBody TransactionRequestDTO dto) {

		TransactionResponseDTO transactionResponseDTO = transactionService.createNewTransaction(dto);
		ApiResponse<TransactionResponseDTO> apiResponse = new ApiResponse<>("CREATED",
				"NEW TRANSACTION CREATED SUCESSFULLY", transactionResponseDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);

	}

	@GetMapping("/transaction/{accountId}")
	public ResponseEntity<ApiResponse<List<TransactionResponseDTO>>> getTransactionByAccountId(
			@PathVariable int accountId) {

		return ResponseEntity.status(HttpStatus.FOUND).body(new ApiResponse<List<TransactionResponseDTO>>("FOUND",
				"List of Account Id retrive suceffuly", transactionService.getTransactionByAccountId(accountId)));

	}

	@PutMapping("/transaction/deposit/balance")
	public ResponseEntity<ApiResponse<TransactionResponseDTO>> updateBalance(
			@RequestBody TransactionRequestDTO transactionRequestDTO) {
		String transType = "DEPOSIT";
		return ResponseEntity.status(HttpStatus.FOUND).body(new ApiResponse<TransactionResponseDTO>("FOUND",
				"Update deposit in balances ", transactionService.Deposit(transactionRequestDTO, transType)));

	}

	@PutMapping("/transaction/Withdraw/balance")
	public ResponseEntity<ApiResponse<TransactionResponseDTO>> updateWithdrawBalance(
			@RequestBody TransactionRequestDTO transactionRequestDTO) {
		String transType = "WITHDROW";
		return ResponseEntity.status(HttpStatus.FOUND).body(new ApiResponse<TransactionResponseDTO>("FOUND",
				"Update deposit in balances ", transactionService.Deposit(transactionRequestDTO, transType)));

	}

}
