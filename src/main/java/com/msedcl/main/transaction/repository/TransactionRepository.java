package com.msedcl.main.transaction.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.msedcl.main.transaction.entity.Transaction;
import java.util.List;


public interface TransactionRepository extends JpaRepository<Transaction, Integer> {
 List<Transaction> findByAccountId(int accountId);
}
