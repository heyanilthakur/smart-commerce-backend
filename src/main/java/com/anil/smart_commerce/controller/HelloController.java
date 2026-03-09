package com.anil.smart_commerce.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String test(){
        return "API Test Successfull";
    }
    @GetMapping("/NEWAPI")
    public String test2(){
        return "NEW API Test Successfull";
    }
}
