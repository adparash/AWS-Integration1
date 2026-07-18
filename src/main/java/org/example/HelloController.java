package org.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/")
    public Map<String, Object> ping() {
        return Map.of(
                "status", "UP",
                "message", "Welcome to the Dutch Cloud Migration POC Application",
                "timestamp", Instant.now().toString()
        );
    }
}