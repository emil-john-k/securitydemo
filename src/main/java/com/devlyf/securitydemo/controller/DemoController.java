package com.devlyf.securitydemo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class DemoController {

    @GetMapping("/public")
    public String publicGet() {
        return "Public GET - anyone can access this!";
    }

    @PostMapping("/public/echo")
    public Map<String, Object> publicPost(@RequestBody Map<String, Object> payload) {
        return Map.of(
                "status", "received",
                "endpoint", "POST /public/echo",
                "payload", payload
        );
    }

    @GetMapping("/user")
    public Map<String, Object> userGet(Authentication auth) {
        return Map.of(
                "endpoint", "GET /user",
                "username", auth.getName(),
                "authorities", auth.getAuthorities()
        );
    }

    @GetMapping("/user/{id}")
    public Map<String, Object> userGetById(@PathVariable String id, Authentication auth) {
        return Map.of(
                "endpoint", "GET /user/" + id,
                "requestedId", id,
                "requestedBy", auth.getName()
        );
    }

    @PostMapping("/user")
    public ResponseEntity<Map<String, Object>> userPost(
            @RequestBody Map<String, Object> payload,
            Authentication auth
    ) {
        Map<String, Object> response = Map.of(
                "endpoint", "POST /user",
                "createdBy", auth.getName(),
                "data", payload
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/admin")
    public Map<String, Object> adminGet(Authentication auth) {
        return Map.of(
                "endpoint", "GET /admin",
                "adminUser", auth.getName(),
                "authorities", auth.getAuthorities()
        );
    }

    @PostMapping("/admin")
    public ResponseEntity<Map<String, Object>> adminPost(
            @RequestBody Map<String, Object> payload,
            Authentication auth
    ) {
        Map<String, Object> response = Map.of(
                "endpoint", "POST /admin",
                "adminUser", auth.getName(),
                "actionPayload", payload
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}