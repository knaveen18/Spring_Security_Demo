package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helocontroller {
    @GetMapping("/hello")
    public String hello(){
        return "hello iii";
    }

}
