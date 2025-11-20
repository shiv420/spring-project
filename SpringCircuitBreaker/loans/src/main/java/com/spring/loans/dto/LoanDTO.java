package com.spring.loans.dto;

public record LoanDTO(
        String cif,
        String loanAccount,
        String type,
        double amount,
        int years) {
}

