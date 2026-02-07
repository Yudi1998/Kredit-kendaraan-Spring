package com.kr.dt.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequestMapping("")
public class dtController {
    @GetMapping("/")
    public String monitoring() {
        return "Monitoring";
    }
    @GetMapping("/TambahData")
    public String tambahdata() {
        return "TambahData";
    }
}