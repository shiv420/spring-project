package com.shgeek.springsec.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class LoginEvent {

    @EventListener
    public void onSuccess(AuthenticationSuccessEvent event){
        log.info("Authentication successfully : {}",event.getAuthentication().getName());
    }
}
