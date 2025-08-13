package com.shubham.BasicAuthentication.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class CustomerController {

    @GetMapping("/get")
    public ResponseEntity<String> helloCustomer(){
        return ResponseEntity.ok("successfully assign this value");
    }

}
