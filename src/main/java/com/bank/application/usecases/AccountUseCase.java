package com.bank.application.usecases;

import com.bank.domain.entity.Account;

public interface AccountUseCase {
    Account getAccountById(String accountId);
    Account saveAccount(Account account);
}
