package com.example.veritas_interview.controller;

import com.example.veritas_interview.model.FirstResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public FirstResponse sayHello() {
        return new FirstResponse("Hello World man!");
    }
}
