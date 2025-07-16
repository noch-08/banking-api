package com.example.bankingapi.dto.account;

public record UpdateAccountRequest(
        String accountNumber,
        String accountCurrency,
        Integer accountTypeId,
        Integer customerId
) {
}
