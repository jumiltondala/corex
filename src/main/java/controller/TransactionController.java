package com.corex.controller;

import com.corex.domain.Transaction;
import com.corex.dto.CreateTransactionRequest;
import com.corex.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<Transaction> create(
            @RequestBody CreateTransactionRequest request
    ) {
        return ResponseEntity.ok(transactionService.create(request));
    }
}
