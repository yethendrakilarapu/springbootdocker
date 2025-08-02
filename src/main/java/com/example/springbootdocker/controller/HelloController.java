package com.example.springbootdocker.controller;

import com.example.springbootdocker.service.RedisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private Integer count = 0;

    @Autowired
    private RedisService service;

    @GetMapping("/hello")
    public String hello() {
        count = count + 1;
        service.saveValue( "count", String.valueOf( count ) );
        return "Hello, World! No of times this page got visited is : " + service.getValue( "count" );
    }
}
