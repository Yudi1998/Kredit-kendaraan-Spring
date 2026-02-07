package com.kr.dt.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/welcome")
public class dtController {
    @GetMapping
    public String welcome() {
        return "Service is running 20";
    }
}
