package com.example.bankingapi.service;


import com.example.bankingapi.dto.account.AccountResponse;
import com.example.bankingapi.dto.account.CreateNewAccount;
import com.example.bankingapi.dto.account.UpdateAccountRequest;

import java.util.List;

public interface AccountService {
    AccountResponse createAccount(CreateNewAccount createNewAccount);
    AccountResponse findAccountByAccountNumber(String accountNumber);
    List<AccountResponse> findAccountByCustomerId(Integer customerId);
    void deleteAccountByAccountNumber(String accountNumber);
    AccountResponse updateAccount(String accountNumber,UpdateAccountRequest dto);
    AccountResponse disableAccountByAccountNumber(String accountNumber, boolean disable);

}
