package com.example.practiceofRest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class healthcheck {
    @GetMapping("health")
    public static String health(){
        return "i am ok ";
    }
}
