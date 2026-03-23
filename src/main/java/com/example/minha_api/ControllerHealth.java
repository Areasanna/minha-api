package com.example.minha_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerHealth {
    @GetMapping("/health")
    public String health(){
        return "API funcionando";
    }
}
