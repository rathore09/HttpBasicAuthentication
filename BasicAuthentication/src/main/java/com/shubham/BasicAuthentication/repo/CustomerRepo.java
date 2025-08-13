package com.shubham.BasicAuthentication.repo;

import com.shubham.BasicAuthentication.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepo extends JpaRepository<Customer,Integer> {
     Optional<Customer> findByUsername(String username);
}
