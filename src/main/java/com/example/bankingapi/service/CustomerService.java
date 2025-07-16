package com.example.bankingapi.service;

import com.example.bankingapi.dto.CreateCustomerRequest;
import com.example.bankingapi.dto.CustomerResponse;
import com.example.bankingapi.dto.UpdateCustomerRequest;

import java.util.List;

public interface CustomerService {
    public CustomerResponse createCustomer(CreateCustomerRequest createCustomerRequest);
    public List<CustomerResponse> getAllCustomers();
    public CustomerResponse getCustomerById(int id);
    public void deleteCustomerById(int id);
    public CustomerResponse updateCustomerById(Integer id,CreateCustomerRequest createCustomerRequest);
    public CustomerResponse getCustomerByPhoneNumber(String phoneNumber);
    public CustomerResponse updateCustomerByPhoneNumber(String phoneNumber, UpdateCustomerRequest updateCustomerRequest);
    void deleteCustomerByPhoneNumber(String phoneNumber);
}
