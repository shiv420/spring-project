package com.shgeek.springsec.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cards")
public class CardsController {

    @GetMapping("/list-cards")
    public List<String> getCards(){
        return List.of("PlatinumCards","SilverCards");
    }
}
