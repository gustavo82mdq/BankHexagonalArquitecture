package com.bank.infrastructure.adapters.input.rest.models.request;

public record TransferRequest(
        String fromAccountId,
        String toAccountId,
        double amount
){}
