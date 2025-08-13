package com.shubham.BasicAuthentication.service;

import com.shubham.BasicAuthentication.entity.Customer;
import com.shubham.BasicAuthentication.repo.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService, UserDetailsService {

    @Autowired
    CustomerRepo  customerRepo;

    @Override
    public Customer resigerCustomer(Customer customer) {

        return customerRepo.save(customer);

    }

    @Override
    public String changePassword(Customer customer) {
        customerRepo.save(customer);
        return "password change successfully";
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Customer customer = customerRepo.findByUsername(username).
                orElseThrow(()-> new UsernameNotFoundException("No user found"));
        GrantedAuthority grantedAuthority = new SimpleGrantedAuthority(customer.getRole());
        return   User.builder()
                .username(customer.getUsername())
                .password(customer.getPassword())
                .authorities(grantedAuthority)
                .build();
    }
}
