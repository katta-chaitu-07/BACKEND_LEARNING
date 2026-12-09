package com.chaitu.spring_practice.DependencyInjection.field;

import com.chaitu.spring_practice.DependencyInjection.field.Address;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class Customer_field {

    @Autowired
    private Address address;

    public String getDetails()
    {
       return address.getAddress();
    }
}
