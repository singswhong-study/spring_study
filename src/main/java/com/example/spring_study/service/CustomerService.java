package com.example.spring_study.service;

import com.example.spring_study.domain.Customer;
import com.example.spring_study.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }

    @Transactional
    public void saveCustomer() throws RuntimeException {
        Customer c = new Customer("테스트2", System.currentTimeMillis());

        customerRepository.save(c);

        if(true){
//            throw new RuntimeException("에러났을때 데이터 확인");
        }
    }

}
