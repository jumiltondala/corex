package com.corex.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transaction")
public class Transaction {

    @Id
    private String id;

    @ManyToOne
    private User fromUser;

    @ManyToOne
    private User toUser;

    private double amount;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    private LocalDateTime createdAt;

    public Transaction() {}

    public Transaction(
            String id,
            User fromUser,
            User toUser,
            double amount,
            TransactionStatus status,
            LocalDateTime createdAt
    ) {
        this.id = id;
        this.fromUser = fromUser;
        this.toUser = toUser;
        this.amount = amount;
        this.status = status;
        this.createdAt = createdAt;
    }

    public void confirm() {
        this.status = TransactionStatus.CONFIRMED;
    }
}
