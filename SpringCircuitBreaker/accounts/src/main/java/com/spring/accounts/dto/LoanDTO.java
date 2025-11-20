package com.spring.accounts.dto;

public record LoanDTO(
        String cif,
        String loanAccount,
        String type,
        double amount,
        int years) {
}

