package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class MemoryController {

    private final List<byte[]> memoryHog = new ArrayList<>();

    @GetMapping("/consume-memory")
    public String consumeMemory() {
        // Выделяем ~50MB и держим в памяти
        memoryHog.add(new byte[50 * 1024 * 1024]);
        return "Memory consumed. Total chunks: " + memoryHog.size()
                + ", approx MB: " + (memoryHog.size() * 50);
    }

    @GetMapping("/release-memory")
    public String releaseMemory() {
        memoryHog.clear();
        return "Memory released";
    }
}
