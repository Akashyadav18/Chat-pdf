package com.spring.ai.pdfChat.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/")
    public String hello(){
        return "Hello from ci/cd pipeline deploy on render";
    }
}
