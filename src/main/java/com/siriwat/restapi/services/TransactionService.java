package com.siriwat.restapi.services;

import java.math.BigDecimal;
import com.siriwat.restapi.entity.Transaction;
import java.util.List;

public interface TransactionService {
    Transaction deposit(String userId, BigDecimal amount);

    Transaction withdraw(String userId, BigDecimal amount);

    List<Transaction> getTransactionHistory(String userId);

    List<Transaction> getAllTransactions();
}