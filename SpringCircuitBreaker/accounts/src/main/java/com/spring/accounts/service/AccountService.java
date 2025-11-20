package com.spring.accounts.service;

import com.spring.accounts.dto.AccountDTO;
import com.spring.accounts.dto.CardsDTO;
import com.spring.accounts.dto.CustomerAccountDTO;
import com.spring.accounts.dto.LoanDTO;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.*;

@Service
@RequiredArgsConstructor
public class AccountService {
    private static final List<AccountDTO> accounts = new CopyOnWriteArrayList<>();
    private static final Logger log = LoggerFactory.getLogger(AccountService.class);
    private final RestClientService restClientService;

    @Value("${service.cards.url}")
    private String CARDS_BASE_URL;// = "http://localhost:9063/api/v1/cards-by-customer/";
    @Value("${service.loans.url}")
    private String LOANS_BASE_URL; //= "http://localhost:9064/api/v1/loan-by-customer/";

    @PostConstruct
    public void loadAccounts() {
        accounts.add(new AccountDTO("850000122", "30001200110", "SA", 1000.25, LocalDate.now()));
        accounts.add(new AccountDTO("850000123", "30001200111", "CA", 2000.00, LocalDate.now()));
        accounts.add(new AccountDTO("850000124", "30001200112", "CASA", 20000.99, LocalDate.now()));
        accounts.add(new AccountDTO("850000125", "30001200113", "JSA", 56000.00, LocalDate.now()));
        accounts.add(new AccountDTO("850000126", "30001200114", "SA", 1000.25, LocalDate.now()));
    }

    public AccountDTO getAccount(String accountNumber) {
        return accounts.stream()
                .filter(acct -> acct.accountNo().equalsIgnoreCase(accountNumber))
                .findFirst().orElse(null);
    }

    public AccountDTO getAccountByCif(String cif) {
        return accounts.stream()
                .filter(acct -> acct.cifNo().equalsIgnoreCase(cif))
                .findFirst().orElse(null);
    }

    public List<AccountDTO> getAccounts() {
        return Collections.unmodifiableList(accounts);
    }

    public AccountDTO addAccount(AccountDTO account) {
        accounts.add(account);
        return account;
    }

    public CustomerAccountDTO getCustomerAccountByCF(String cif) {
        CompletableFuture<LoanDTO> loans = CompletableFuture.supplyAsync(() -> getLoanCustomer(cif));
        CompletableFuture<List<CardsDTO>> cards = CompletableFuture.supplyAsync(() -> getCardsByCustomer(cif));
        CompletableFuture<AccountDTO> accounts = CompletableFuture.supplyAsync(() -> getAccountByCif(cif));
        try {
            var cf = CompletableFuture
                    .allOf(loans, cards, accounts)
                    .thenApply(result -> {
                        try {
                            return new CustomerAccountDTO(
                                    accounts.get(), cards.get(), loans.get());
                        } catch (ExecutionException | InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    });
            return cf.get();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public CustomerAccountDTO getCutomerAccountInfoByScope(String cif) {

        try (var scope = new StructuredTaskScope<>()) {
            var account = scope.fork(() -> getAccountByCif(cif));
            var loan = scope.fork(() -> getLoanCustomer(cif));
            var cards = scope.fork(() -> getCardsByCustomer(cif));
            scope.join();
            return new CustomerAccountDTO(account.get(), cards.get(), loan.get());

        } catch (Exception e) {
            throw new RuntimeException(STR."Unable to process request \{e.getMessage()}");
        }


    }

    public CustomerAccountDTO getCustomerAndAccountInfo(String cif) {

        try (var svc = Executors.newVirtualThreadPerTaskExecutor()) {

            // Future<List<CardsDTO>> cards = svc.submit(() -> getCardsByCustomer(cif));
            Future<LoanDTO> loans = svc.submit(() -> getLoanCustomer(cif));
            Future<AccountDTO> account = svc.submit(() -> getAccountByCif(cif));
            return new CustomerAccountDTO(account.get(), null, loans.get());

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Unable to process request." + e.getMessage());
        }
    }


    private List<CardsDTO> getCardsByCustomer(String cif) {
        String url = new StringBuilder().append(CARDS_BASE_URL).append("cards-by-customer/").append(cif).toString();
        log.info("execution cards url {}", url);

        List<CardsDTO> list = restClientService.invokeGetParameterize(url,
                new ParameterizedTypeReference<>() {
                }, Collections.emptyList());

        return list;

    }

    private LoanDTO getLoanCustomer(String cif) {
        String url = new StringBuilder().append(LOANS_BASE_URL).append("loan-by-customer/").append(cif).toString();
        log.info("execution loans url {}", url);
        return restClientService.invockeGet(url, LoanDTO.class, null);

    }


}
