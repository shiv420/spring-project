package com.spring.cards.controller;

import com.spring.cards.CardsService;
import com.spring.cards.dto.CardsDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping(path = "/api/v1", produces = MediaType.APPLICATION_JSON_VALUE,
        consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.TEXT_PLAIN_VALUE})

public class CardsController {

    private final CardsService service;

    @Autowired
    public CardsController(CardsService service) {
        this.service = service;
    }

    @GetMapping(value = "/cards")
    public List<CardsDTO> getCards() {
        return service.getCards();
    }

    @PostMapping(path = "/add-card")
    public CardsDTO addCard(@RequestBody CardsDTO card) {
        return service.addCards(card);
    }

    @GetMapping(value = "/thread")
    public String getThreadType() {
        return Thread.currentThread().toString();
    }

    @GetMapping(path = "/cards-by-customer/{cif}")
    public List<CardsDTO> getCardsByCustomer(@PathVariable("cif") String cif) {
        return service.getCardByCustomer(cif);
    }


}
