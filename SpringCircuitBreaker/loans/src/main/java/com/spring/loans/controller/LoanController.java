package com.spring.loans.controller;

import com.spring.loans.dto.LoanDTO;
import com.spring.loans.sevice.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/v1", produces = {MediaType.APPLICATION_JSON_VALUE,
        MediaType.TEXT_PLAIN_VALUE}, consumes = {MediaType.APPLICATION_JSON_VALUE})

public class LoanController {
    private final LoanService loanService;

    @GetMapping(value = "/loans")
    public List<LoanDTO> getLoans() {
        return loanService.getLoans();
    }

    @GetMapping(value = "/loan-by-customer/{cif}")
    public LoanDTO getLoans(@PathVariable("cif") String cif) {
        return loanService.getLoanByCIF(cif);
    }

    @PostMapping(value = "/process-loan")
    public LoanDTO addLoan(@RequestBody LoanDTO dto) {
        return loanService.addLoan(dto);
    }


}
