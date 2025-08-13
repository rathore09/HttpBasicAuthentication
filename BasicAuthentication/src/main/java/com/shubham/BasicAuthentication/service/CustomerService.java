package com.shubham.BasicAuthentication.service;

import com.shubham.BasicAuthentication.entity.Customer;

public interface CustomerService {
    public Customer resigerCustomer(Customer customer);
    public  String changePassword(Customer customer);

}
