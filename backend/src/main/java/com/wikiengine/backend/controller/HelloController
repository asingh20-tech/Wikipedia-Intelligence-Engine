package com.wikiengine.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public Student hello(){
        return new Student("Aditya", 20);
    }
}
record Student(String name, int age) {}
