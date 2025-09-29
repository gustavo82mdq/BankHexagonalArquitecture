package com.bank.infrastructure.adapters.output.jpa.mapper;

import com.bank.domain.entity.Account;
import com.bank.domain.entity.Holder;
import com.bank.domain.vo.TaxIdentifierType;
import com.bank.infrastructure.adapters.output.jpa.data.AccountEntity;
import com.bank.infrastructure.adapters.output.jpa.data.HolderEntity;

public class AccountMapper {

    public static Account toDomain(AccountEntity accountEntity) {
        if (accountEntity == null) {
            return null;
        }

        return Account.builder()
                .accountId(accountEntity.getId().toString())
                .holder(Holder.builder()
                        .taxIdentifierType(TaxIdentifierType.fromValue(accountEntity.getHolder().getTaxIdentifierType()))
                        .taxIdentifierValue(accountEntity.getHolder().getTaxIdentifierValue())
                        .name(accountEntity.getHolder().getName())
                        .lastName(accountEntity.getHolder().getLastName())
                        .build()
                )
                .balance(accountEntity.getBalance())
                .build();
    }

    public static AccountEntity toEntity(Account account) {
        return AccountEntity.builder()
                .id(java.util.UUID.fromString(account.getAccountId()))
                .holder(HolderEntity.builder()
                        .taxIdentifierType(account.getHolder().getTaxIdentifierType().name())
                        .taxIdentifierValue(account.getHolder().getTaxIdentifierValue())
                        .name(account.getHolder().getName())
                        .lastName(account.getHolder().getLastName())
                        .build()
                )
                .balance(account.getBalance())
                .build();
    }
}
