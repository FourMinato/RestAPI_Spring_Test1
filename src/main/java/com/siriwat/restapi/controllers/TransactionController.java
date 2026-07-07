package com.siriwat.restapi.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.siriwat.restapi.dto.TransactionRequest;
import com.siriwat.restapi.entity.Transaction;
import com.siriwat.restapi.services.TransactionService;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    @Autowired
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public List<Transaction> getAllTransaction() {
        return transactionService.getAllTransactions();
    }

    // API สำหรับดึงประวัติการทำรายการของ User
    @GetMapping("/user/{userId}")
    public List<Transaction> getTransactionHistory(@PathVariable String userId) {
        return transactionService.getTransactionHistory(userId);
    }

    // API สำหรับฝากเงิน (DEPOSIT)
    @PostMapping("/deposit")
    @ResponseStatus(HttpStatus.CREATED) // ตอบกลับ 201 Created เมื่อทำรายการสำเร็จ
    public Transaction deposit(@RequestBody TransactionRequest request) {
        return transactionService.deposit(request.getUserId(), request.getAmount());
    }

    // API สำหรับถอนเงิน (WITHDRAW)
    @PostMapping("/withdraw")
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction withdraw(@RequestBody TransactionRequest request) {
        return transactionService.withdraw(request.getUserId(), request.getAmount());
    }
}