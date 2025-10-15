package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import java.util.HashMap;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @RestController
    @CrossOrigin(origins = "*")
    class MockController {
        @GetMapping("/api/mock")
        public Map<String, String> getMockData() {
            Map<String, String> response = new HashMap<>();
            response.put("message", "Hello from the backend!");
            return response;
        }
    }
}