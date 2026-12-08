package com.chaitu.spring_practice.DependencyInjection.constructor;

import com.chaitu.spring_practice.DependencyInjection.constructor.MessageService;
import org.springframework.stereotype.Component;

@Component
public class customer {

    private final MessageService messageService;

    public customer(MessageService messageService)
    {
        this.messageService = messageService;
    }



    public String display()
    {

       return messageService.getMessage();
    }
}
