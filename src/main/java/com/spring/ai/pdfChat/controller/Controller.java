package com.spring.ai.pdfChat.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class Controller {

    @GetMapping("/ping")
    public String ping(){
        return "Hello from ci/cd pipeline deploy on render and health check";
    }
}
