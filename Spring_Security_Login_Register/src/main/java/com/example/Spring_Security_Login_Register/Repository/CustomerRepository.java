package com.example.Spring_Security_Login_Register.Repository;

import com.example.Spring_Security_Login_Register.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Integer> {


}
