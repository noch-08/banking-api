package com.example.bankingapi.dto;

import lombok.Builder;

@Builder
public record CustomerResponse(
        String fullName,
        String email,
        String phoneNumber
) {

}
