package com.example.bankingapi.service.impl;

import com.example.bankingapi.domain.Account;
import com.example.bankingapi.dto.account.AccountResponse;
import com.example.bankingapi.dto.account.CreateNewAccount;
import com.example.bankingapi.dto.account.UpdateAccountRequest;
import com.example.bankingapi.mapper.AccountMapper;
import com.example.bankingapi.repository.AccountRepository;
import com.example.bankingapi.service.AccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;

    @Override
    public AccountResponse createAccount(CreateNewAccount createNewAccount) {
        Account account = accountMapper.toAccount(createNewAccount);
        account.setIsDeleted(false);
        accountRepository.save(account);
        return accountMapper.fromAccount(account);
    }

    @Override
    public AccountResponse findAccountByAccountNumber(String accountNumber) {
        log.info("Find account by account number {}", accountNumber);
        Account account = accountRepository.findAccountsByAccountNumberIgnoreCase(accountNumber).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Account not found"));
        log.info("Found account {}", account.toString());
        return accountMapper.fromAccount(account);
    }

    @Override
    public List<AccountResponse> findAccountByCustomerId(Integer customerId) {
        List<Account> account = accountRepository.findAccountsByCustomer_Id(customerId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Account not found"));
        return account.stream().map(accountMapper::fromAccount).toList();
    }

    @Override
    public void deleteAccountByAccountNumber(String accountNumber) {
        Account account = accountRepository.findAccountsByAccountNumberIgnoreCase(accountNumber).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Account not found"));
        accountRepository.delete(account);
    }

    @Override
    public AccountResponse updateAccount(String accountNumber,UpdateAccountRequest dto) {

        Account account = accountRepository.findAccountsByAccountNumberIgnoreCase(accountNumber).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Account not found"));
        log.info("Updating account {}", account);

        accountMapper.updateAccount(dto, account);
        Account newAccount = accountRepository.save(account);
        return accountMapper.fromAccount(newAccount);
    }

    @Override
    public AccountResponse disableAccountByAccountNumber(String accountNumber, boolean disable) {
        Account account = accountRepository.findAccountsByAccountNumberIgnoreCase(accountNumber).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Account not found"));
        account.setIsDeleted(disable);
        Account newAccount = accountRepository.save(account);
        return accountMapper.fromAccount(newAccount);
    }
}
