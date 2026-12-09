package com.chaitu.spring_practice.DependencyInjection.setter;

import com.chaitu.spring_practice.DependencyInjection.setter.Address_setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class customer_setter {

    private Address_setter address;

    @Autowired
    public void setAddress(Address_setter address)
    {
        this.address = address;
    }

    public void displayCustomer()
    {
        System.out.println(address.getAddress());
    }
}
