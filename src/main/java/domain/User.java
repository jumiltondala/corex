package com.corex.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class User {

    @Id
    private String id;

    private String name;

    private int successfulTransactions;

    private TrustLevel trustLevel;

    public User() {}

    public User(String id, String name) {
        this.id = id;
        this.name = name;
        this.successfulTransactions = 0;
        this.trustLevel = TrustLevel.NEW;
    }

    public String getId() { return id; }
    public TrustLevel getTrustLevel() { return trustLevel; }
}
