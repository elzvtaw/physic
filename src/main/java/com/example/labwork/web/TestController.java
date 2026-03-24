package com.example.labWork.web;  // ЗАМЕНИТЕ на ваш пакет!

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/test")
    public String test() {
        return "Приложение работает!";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}