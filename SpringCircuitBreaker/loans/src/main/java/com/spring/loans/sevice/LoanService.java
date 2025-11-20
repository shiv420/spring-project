package com.spring.loans.sevice;

import com.spring.loans.dto.LoanDTO;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;


import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class LoanService {
    private static final List<LoanDTO> LOANS = new CopyOnWriteArrayList<>();

    @PostConstruct
    private void loadLoans() {
        LOANS.add(new LoanDTO("850000122", "LMPG000012", "CAR LOAN", 30000.00, 5));
        LOANS.add(new LoanDTO("850000123", "LMPG000013", "HOME LOAN", 1130000.00, 25));
        LOANS.add(new LoanDTO("850000124", "LMPG000014", "PAPL", 130000.00, 5));
        LOANS.add(new LoanDTO("850000125", "LMPG000015", "EDU LOAN", 100000.00, 5));

    }

    public List<LoanDTO> getLoans() {
        return Collections.unmodifiableList(LOANS);
    }

    public LoanDTO getLoanByCIF(String cif) {
        LoanDTO loan = LOANS.stream()
                .filter(l -> l.cif().equalsIgnoreCase(cif))
                .findFirst().orElse(null);

        return loan;

    }

    public LoanDTO addLoan(LoanDTO loan) {
        LOANS.add(loan);
        return loan;
    }
}
