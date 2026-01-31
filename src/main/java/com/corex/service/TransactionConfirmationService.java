package com.corex.service;

import com.corex.domain.Transaction;
import com.corex.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class TransactionConfirmationService {

    private final TransactionRepository transactionRepository;

    public TransactionConfirmationService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public Transaction confirm(String transactionId) {

        Transaction transaction = transactionRepository
                .findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        transaction.confirm(); // método que existe na entidade Transaction

        return transactionRepository.save(transaction);
    }
}
