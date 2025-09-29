package com.bank.application.ports.input;

import com.bank.application.ports.output.AccountOutputPort;
import com.bank.application.usecases.AccountUseCase;
import com.bank.domain.entity.Account;
import org.springframework.stereotype.Component;

@Component
public class AccountInputPort implements AccountUseCase {

    private final AccountOutputPort accountOutputPort;

    public AccountInputPort(AccountOutputPort accountOutputPort) {
        this.accountOutputPort = accountOutputPort;
    }

    @Override
    public Account getAccountById(String accountId) {
        return accountOutputPort.getById(accountId);
    }

    @Override
    public Account saveAccount(Account account) {
        return accountOutputPort.saveAccount(account);
    }
}
