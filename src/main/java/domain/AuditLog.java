package com.corex.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String action;
    private String actor;
    private LocalDateTime createdAt;

    protected AuditLog() {}

    public AuditLog(String action, String actor) {
        this.action = action;
        this.actor = actor;
        this.createdAt = LocalDateTime.now();
    }
}
