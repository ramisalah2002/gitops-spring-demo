package com.example.gitopsdemo.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    @Value("${app.version}")
    private String version;

    @Value("${app.env:dev}")
    private String env;

    @GetMapping("/health")
    public String health() {
        return "OK";
    }

    @GetMapping("/version")
    public String version() {
        return version;
    }

    @GetMapping("/config")
    public String config() {
        return "Environment = " + env;
    }
}
