package com.shgeek.springsec.controller;

import com.shgeek.springsec.model.Customer;
import com.shgeek.springsec.service.UserOperationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class CustomerController {

    final UserOperationService service;

    @PostMapping("/register")
    public ResponseEntity<String> saveCustomer(@RequestBody Customer cus){
        Long custId = service.saveCustomer(cus);

        if(custId > 0)
            return new ResponseEntity<>("Customer created successfully",
                    HttpStatus.CREATED);
        else
            return new ResponseEntity<>("Customer creation failed",
                    HttpStatus.BAD_REQUEST);



    }

}
