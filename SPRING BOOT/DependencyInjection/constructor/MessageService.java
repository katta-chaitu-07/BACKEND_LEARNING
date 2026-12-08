package com.chaitu.spring_practice.DependencyInjection.constructor;

import org.springframework.stereotype.Component;

@Component
public class MessageService {

    public String getMessage()
    {
        return "Message from the constructor (constructor injection) ";
    }
}
