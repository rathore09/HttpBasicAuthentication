package com.shubham.BasicAuthentication.controller;

import com.shubham.BasicAuthentication.entity.Customer;
import com.shubham.BasicAuthentication.entity.LoginModel;
import com.shubham.BasicAuthentication.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class RegistrationAndLoginController {

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    CustomerService  customerService;
    @PostMapping("/register")
    public ResponseEntity<Customer> register(@RequestBody Customer  customer){
        customer.setPassword(passwordEncoder.encode(customer.getPassword()));
        return new ResponseEntity<>(customerService.resigerCustomer(customer), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginModel loginModel){

        Authentication authentication =  authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginModel.getUsername(),loginModel.getPassword())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);

        return ResponseEntity.ok("Login successfully");
    }

    @PutMapping("/change")
    public ResponseEntity<String> changePasswordd(@RequestBody Customer customer,@RequestParam String newPassword){
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(customer.getUsername(),customer.getPassword())
        );
        customer.setPassword(passwordEncoder.encode(newPassword));
       return ResponseEntity.ok(customerService.changePassword(customer));

    }

}
