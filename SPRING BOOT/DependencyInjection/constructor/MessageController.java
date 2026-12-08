package com.chaitu.spring_practice.DependencyInjection.constructor;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService)
    {
        this.messageService = messageService;
    }

    @GetMapping("/DependencyInjection/constructor/")
    public String getMessage()
    {
          return messageService.getMessage();
    }




}
