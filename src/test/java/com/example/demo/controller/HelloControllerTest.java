package com.example.demo.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.service.HelloService;
import com.example.demo.dto.HelloResponse;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = HelloController.class)
public class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private HelloService helloService;

    @Test
    public void helloEndpointReturns200AndMessage() throws Exception {
        when(helloService.getHello()).thenReturn(new HelloResponse("Hello from Spring Boot!", 200));

        String expectedJson = "{\"message\":\"Hello from Spring Boot!\",\"code\":200}";

        mockMvc.perform(get("/api/hello"))
                .andExpect(status().isOk())
                .andExpect(content().json(expectedJson));
    }
}