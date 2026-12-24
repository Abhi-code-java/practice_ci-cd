package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api")
@RestController
public class MyController {

    @GetMapping("/hello")
    public static ResponseEntity<String> gethello(){
        return ResponseEntity.ok("you are in system bro");
    }

}
