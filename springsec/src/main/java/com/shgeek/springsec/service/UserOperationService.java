package com.shgeek.springsec.service;

import com.shgeek.springsec.model.Customer;
import com.shgeek.springsec.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor

public class UserOperationService {
    private final CustomerRepository repository;
    private final PasswordEncoder encoder;

    public Long saveCustomer(Customer customer){
        String hasPwd = encoder.encode(customer.getPwd());
        customer.setPwd(hasPwd);
        Customer cus =  repository.save(customer);
        return  Optional.of(cus).map(Customer :: getId).orElse(0L);
    }


}
