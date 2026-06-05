package com.msedcl.main.transaction.client;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.msedcl.main.transaction.common.ApiResponse;
import com.msedcl.main.transaction.dto.AccountResponseDTO;
import com.msedcl.main.transaction.dto.BalanceUpdateRequestDTO;
import com.msedcl.main.transaction.exception.AccountNotFoundException;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class AccountRESTClient {
	private RestTemplate restTemplate;

	public AccountResponseDTO getAccountByAccountId(int accountId) {
		String url = "http://localhost:8080/accountapi/accounts/" + accountId;
		try {
			ResponseEntity<ApiResponse<AccountResponseDTO>> respose = restTemplate.exchange(url, HttpMethod.GET, null,
					// converting JSON into object of ApiResponse<AccountResponseDTO>
					new ParameterizedTypeReference<ApiResponse<AccountResponseDTO>>() {
					});

			return respose.getBody().getData();
		} catch (HttpClientErrorException.NotFound e) {
			throw new AccountNotFoundException("Invalid account id ::" + accountId);
		}

	}

	public AccountResponseDTO updateBalance(BalanceUpdateRequestDTO balanceUpdateRequestDTO) {
		String url = "http://localhost:8080/accountapi/accounts/balance";
		HttpEntity<BalanceUpdateRequestDTO> entity = new HttpEntity<>(balanceUpdateRequestDTO);
		try {
			ResponseEntity<ApiResponse<AccountResponseDTO>> respose = restTemplate.exchange(url, HttpMethod.PUT, entity,
					// converting JSON into object of ApiResponse<AccountResponseDTO>
					new ParameterizedTypeReference<ApiResponse<AccountResponseDTO>>() {
					});

			return respose.getBody().getData();
		} catch (HttpClientErrorException.NotFound e) {
			throw new AccountNotFoundException("Invalid balance ::" + balanceUpdateRequestDTO.getAccountId());
		}

	}

}
