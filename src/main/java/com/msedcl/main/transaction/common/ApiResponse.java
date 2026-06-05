package com.msedcl.main.transaction.common;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {
	private String status;
	private String message;
	private T Data;
}
