package com.example.bankingapi.dto.account;

import com.example.bankingapi.domain.Customer;

public record AccountResponse(
        Integer id,
        Customer customer,
        Double balance,
        Integer accountType,
        String accountNumber,
        String accountCurrency
) {
}
