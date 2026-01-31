package com.corex.service;

import com.corex.domain.*;
import com.corex.dto.CreateTransactionRequest;
import com.corex.repository.TransactionRepository;
import com.corex.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    public TransactionService(
            TransactionRepository transactionRepository,
            UserRepository userRepository
    ) {
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Transaction create(CreateTransactionRequest request) {

        User fromUser = userRepository.findById(request.fromUserId)
                .orElseThrow(() -> new RuntimeException("From user not found"));

        User toUser = userRepository.findById(request.toUserId)
                .orElseThrow(() -> new RuntimeException("To user not found"));

        Transaction transaction = new Transaction(
                UUID.randomUUID().toString(),
                fromUser,
                toUser,
                request.amount,
                TransactionStatus.CREATED,
                LocalDateTime.now()
        );

        return transactionRepository.save(transaction);
    }
}
