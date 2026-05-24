package com.hector.schoolapi.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class TestController {

    @GetMapping("/hello")
    public String hello() {

        return "JWT ACCESS GRANTED";
    }
}