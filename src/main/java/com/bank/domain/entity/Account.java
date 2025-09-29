package com.bank.domain.entity;

import lombok.Builder;
import lombok.Data;
import lombok.NonNull;
import org.springframework.validation.annotation.Validated;

@Data
@Builder
@Validated
public class Account {
    @NonNull
    private final String accountId;
    private final Holder holder;
    private double balance;
}
