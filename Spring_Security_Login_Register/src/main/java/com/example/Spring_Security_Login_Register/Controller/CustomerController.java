package com.example.Spring_Security_Login_Register.Controller;

import com.example.Spring_Security_Login_Register.Entity.Customer;
import com.example.Spring_Security_Login_Register.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/register")
    public ResponseEntity<String>registerCustomer(@RequestBody Customer customer){
      boolean status=customerService.saveCustomer(customer);
      if(status){
          return new ResponseEntity<>("Customer registered successfully", HttpStatus.CREATED);
      }
      else{
          return new ResponseEntity<>("Customer not registered", HttpStatus.BAD_REQUEST);
      }
    }
}
