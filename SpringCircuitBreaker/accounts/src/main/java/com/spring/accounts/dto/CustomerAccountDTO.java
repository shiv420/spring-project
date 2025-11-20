package com.spring.accounts.dto;

import java.util.List;

public record CustomerAccountDTO(AccountDTO accounts, List<CardsDTO> cards, LoanDTO loan) {
}
