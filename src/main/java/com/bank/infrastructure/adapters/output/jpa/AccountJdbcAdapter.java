package com.bank.infrastructure.adapters.output.jpa;

import com.bank.application.ports.output.AccountOutputPort;
import com.bank.domain.entity.Account;
import com.bank.infrastructure.adapters.output.jpa.mapper.AccountMapper;
import com.bank.infrastructure.adapters.output.jpa.repository.AccountRepository;
import com.bank.infrastructure.adapters.output.jpa.repository.HolderRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class AccountJdbcAdapter implements AccountOutputPort {

    private final AccountRepository accountRepository;
    private final HolderRepository holderRepository;

    public AccountJdbcAdapter(AccountRepository accountRepository, HolderRepository holderRepository) {
        this.accountRepository = accountRepository;
        this.holderRepository = holderRepository;
    }

    @Override
    public Account getById(String accountId) {
        return accountRepository.findById(UUID.fromString(accountId))
                .map(AccountMapper::toDomain)
                .orElse(null);
    }

    @Override
    public Account saveAccount(Account account) {
        var accountEntity = AccountMapper.toEntity(account);
        accountEntity.setHolder(holderRepository.findByTaxIdentifierTypeAndTaxIdentifierValue(
                accountEntity.getHolder().getTaxIdentifierType(),
                accountEntity.getHolder().getTaxIdentifierValue()
        ).orElse(null));
        return AccountMapper.toDomain(accountRepository.save(accountEntity));
    }
}
