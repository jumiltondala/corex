package com.corex.aplication.service;

import org.springframework.stereotype.Service;

@Service
public class HealthService {

    public String status() {
        return "Corex API viva e saudável ✅";
    }
}
