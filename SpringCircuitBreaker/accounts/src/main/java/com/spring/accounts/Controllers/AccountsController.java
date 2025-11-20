package com.spring.accounts.Controllers;

import com.spring.accounts.dto.CustomerAccountDTO;
import com.spring.accounts.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/v1", produces = MediaType.APPLICATION_JSON_VALUE,
        consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.TEXT_PLAIN_VALUE}
)
@RequiredArgsConstructor
public class AccountsController {

    private final AccountService service;

    @GetMapping(value = "/account-info/{cif}")
    public CustomerAccountDTO getCustomerAccount(@PathVariable("cif") String cif) {
        return service.getCutomerAccountInfoByScope(cif);
    }


}
