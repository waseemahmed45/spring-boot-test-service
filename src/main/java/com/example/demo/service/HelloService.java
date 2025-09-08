package com.example.demo.service;

import com.example.demo.dto.HelloResponse;
import org.springframework.stereotype.Service;

@Service
public class HelloService {
    public HelloResponse getHello() {
        return new HelloResponse("Hello from Spring Boot!", 200);
    }
}
