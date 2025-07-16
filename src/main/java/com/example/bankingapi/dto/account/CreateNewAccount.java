package com.example.bankingapi.dto.account;

public record CreateNewAccount(
        Integer customerId,
        Integer accountTypeId,
        String accountNumber,
        String accountCurrency,
        Double balance
) {
}
