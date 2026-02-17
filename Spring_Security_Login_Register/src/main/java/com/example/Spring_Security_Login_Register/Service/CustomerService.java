package com.example.Spring_Security_Login_Register.Service;

import com.example.Spring_Security_Login_Register.Entity.Customer;
import com.example.Spring_Security_Login_Register.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    public BCryptPasswordEncoder pwdEncoder;

    @Autowired
    private CustomerRepository customerRepository;

    public boolean saveCustomer(Customer customer){

        String encodedPwd= pwdEncoder.encode(customer.getPassword());
        customer.setPassword(encodedPwd);

        Customer savedCustomer = customerRepository.save(customer);
        return savedCustomer != null;
    }

}
