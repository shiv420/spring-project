package com.spring.cards.dto;


public record CardsDTO(
        Long cardId,
        String name,
        String type,
        String expiryDate,
        String issueDate,
        String issuerBank,
        String cif) {
}
