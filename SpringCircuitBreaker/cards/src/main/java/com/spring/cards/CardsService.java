package com.spring.cards;

import com.spring.cards.dto.CardsDTO;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

@Service
public class CardsService {
    private static final List<CardsDTO> CARDS = new CopyOnWriteArrayList<>();

    @PostConstruct
    public void loadCards() {
        CARDS.add(new CardsDTO(1001L, "HSBC Premium", "VISA", "09 Sep 2027",
                "08 Oct 2025", "HSBC", "850000128"));
        CARDS.add(new CardsDTO(1002l, "HDFC Premium", "MasterCards", "09 Sep 2027",
                "08 Oct 2025", "HDFC", "850000122"));
        CARDS.add(new CardsDTO(1003L, "AU Premium", "VISA", "09 Sep 2027",
                "08 Oct 2025", "AU", "850000123"));

    }

    public List<CardsDTO> getCards() {
        return Collections.unmodifiableList(CARDS);
    }

    public CardsDTO addCards(CardsDTO card) {
        CARDS.add(card);

        return card;
    }

    public List<CardsDTO> getCardByCustomer(String cif) {

        List<CardsDTO> cardList = CARDS.stream()
                .filter(crd -> crd.cif().equalsIgnoreCase(cif))
                .collect(Collectors.toList());
        return cardList;

    }


}
