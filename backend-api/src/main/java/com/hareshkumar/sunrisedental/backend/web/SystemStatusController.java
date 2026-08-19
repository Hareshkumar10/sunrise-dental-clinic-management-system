package com.hareshkumar.sunrisedental.backend.web;

import java.time.Instant;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public/status")
public class SystemStatusController {
    @GetMapping
    public Map<String, Object> status() {
        return Map.of("status", "available", "timestamp", Instant.now().toString());
    }
}
