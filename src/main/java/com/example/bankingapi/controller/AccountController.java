package com.example.bankingapi.controller;

import com.example.bankingapi.dto.account.AccountResponse;
import com.example.bankingapi.dto.account.CreateNewAccount;
import com.example.bankingapi.dto.account.DisableAccount;
import com.example.bankingapi.dto.account.UpdateAccountRequest;
import com.example.bankingapi.service.AccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public AccountResponse createAccount(@RequestBody CreateNewAccount createNewAccount) {
        log.info("Create new account {}", createNewAccount);
        return accountService.createAccount(createNewAccount);
    }

    @GetMapping("/{actNo}")
    public AccountResponse findAccountByAccountNumber(@PathVariable String accountNumber) {
        log.info("Find account by account number {}", accountNumber);
        return accountService.findAccountByAccountNumber(accountNumber);
    }

    @GetMapping("/by-customer/{customer}")
    public List<AccountResponse> findAccountByCustomerId(@PathVariable Integer customerId) {
        return accountService.findAccountByCustomerId(customerId);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{actNo}")
    public void deleteAccountByAccountNumber(@PathVariable String accountNumber) {
        accountService.deleteAccountByAccountNumber(accountNumber);

    }

    @PutMapping("/{actNo}")
    public AccountResponse updateAccount(@PathVariable String accountNumber, @RequestBody UpdateAccountRequest dto) {
        return accountService.updateAccount(accountNumber,dto);
    }

    @PatchMapping("/{actNo}/disable")
    public AccountResponse disableAccountByAccountNumber(@PathVariable String actNo, @RequestBody DisableAccount disableAccount) {
        return accountService.disableAccountByAccountNumber(actNo,disableAccount.is_deleted());
    }
}
