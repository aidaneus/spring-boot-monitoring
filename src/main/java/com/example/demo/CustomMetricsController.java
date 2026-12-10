package com.example.demo;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomMetricsController {

    private final Counter customCounter;

    public CustomMetricsController(MeterRegistry registry) {
        this.customCounter = Counter.builder("my_app_custom_requests_total")
                .description("Total custom requests")
                .register(registry);
    }

    @GetMapping("/ok")
    public ResponseEntity<String> ok() {
        return ResponseEntity.ok("OK");
    }

    @GetMapping("/not-found")
    public ResponseEntity<String> notFound() {
        return ResponseEntity.status(404).body("Not Found");
    }

    @GetMapping("/error")
    public ResponseEntity<String> error() {
        return ResponseEntity.status(500).body("Internal Server Error");
    }

    @GetMapping("/custom-metric")
    public String custom() {
        customCounter.increment();
        return "Metric incremented. Total: " + customCounter.count();
    }
}
