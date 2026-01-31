package com.corex.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/test-500")
    public String test500() {
        String s = null;
        return s.toString(); // NullPointerException
    }
}
