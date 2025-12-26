package com.fooddelivery.customer_service.service;


import com.fooddelivery.customer_service.dto.request.CreateCustomer;
import com.fooddelivery.customer_service.dto.response.CustomerResponse;
import com.fooddelivery.customer_service.model.Customer;
import com.fooddelivery.customer_service.repository.CustomerRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final ModelMapper modelMapper;

    public CustomerService(CustomerRepository customerRepository, ModelMapper modelMapper) {
        this.customerRepository = customerRepository;
        this.modelMapper = modelMapper;
    }

    public CustomerResponse createCustomer(CreateCustomer request){
        Customer customer = modelMapper.map(request, Customer.class);
        Customer saved = customerRepository.save(customer);
        return modelMapper.map(saved, CustomerResponse.class);
    }

    public CustomerResponse getCustomerById(Long id){
        return customerRepository.findById(id)
                .map(customer -> modelMapper.map(customer, CustomerResponse.class))
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public List<CustomerResponse> getAllCustomers(){
        return customerRepository.findAll()
                .stream()
                .map(customer -> modelMapper.map(customer, CustomerResponse.class))
                .toList();
    }

    public CustomerResponse updateCustomer(Long id, CreateCustomer request){
        Customer customer = modelMapper.map(request, Customer.class);
        return modelMapper.map(customerRepository.save(customer), CustomerResponse.class);

    }

    public void deleteCustomer(Long id){
        customerRepository.deleteById(id);
    }





}
