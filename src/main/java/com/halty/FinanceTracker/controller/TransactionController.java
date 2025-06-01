package com.halty.FinanceTracker.controller;

import com.halty.FinanceTracker.entity.Transaction;
import com.halty.FinanceTracker.entity.User;
import com.halty.FinanceTracker.repository.TransactionRepository;
import com.halty.FinanceTracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    private List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    @GetMapping("/user/{userId}")
    private List<Transaction> getAllTransactionsByUser(@PathVariable Long userId) {
        return transactionRepository.findByUser_IdOrderByDateDesc(userId);
    }

    @PostMapping("/user/{userId}")
    public Transaction createTransaction(@PathVariable Long userId, @RequestBody Transaction transaction) {
        User user = userRepository.findById(userId).orElseThrow();
        transaction.setUser(user);
        return transactionRepository.save(transaction);
    }

    @PostMapping
    public Transaction createTransaction(@RequestBody Transaction transaction) {
        return transactionRepository.save(transaction);
    }

}
