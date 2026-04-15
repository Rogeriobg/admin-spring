package com.telemedicina.features.test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/test")
    public String test() {
        return "Projeto rodando!";
    }

    @GetMapping("/secure")
    public String secure() {
        return "ACESSO LIBERADO 🔥";
    }
}
