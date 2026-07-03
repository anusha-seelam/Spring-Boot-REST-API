package com.mru.Ds.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DsController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello, World!";
    }

}