package com.spring.accounts.dto;

import java.time.LocalDate;

public record AccountDTO(
        String cifNo,
        String accountNo,
        String accountType,
        double balance,
        LocalDate createDate) {
}
