package com.spring.accounts.dto;


public record CardsDTO(
        Long cardId,
        String name,
        String type,
        String expiryDate,
        String issueDate,
        String issuerBank,
        String cif) {
}
