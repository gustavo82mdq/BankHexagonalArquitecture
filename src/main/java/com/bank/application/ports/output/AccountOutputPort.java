package com.bank.application.ports.output;

import com.bank.domain.entity.Account;

public interface AccountOutputPort {
    Account getById(String accountId);
    Account saveAccount(Account account);
}
