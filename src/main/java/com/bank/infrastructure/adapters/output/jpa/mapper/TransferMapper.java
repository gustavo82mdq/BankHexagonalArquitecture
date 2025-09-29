package com.bank.infrastructure.adapters.output.jpa.mapper;

import com.bank.domain.entity.Transfer;
import com.bank.domain.vo.TransferStatus;
import com.bank.infrastructure.adapters.output.jpa.data.AccountEntity;
import com.bank.infrastructure.adapters.output.jpa.data.TransferEntity;

import java.time.Instant;
import java.util.UUID;

public class TransferMapper {

    public static TransferEntity toEntity(Transfer transfer) {

        return TransferEntity.builder()
                .id(transfer.getTransferId())
                .fromAccount(AccountEntity.builder().id(UUID.fromString(transfer.getFromAccount().getAccountId())).build())
                .toAccount(AccountEntity.builder().id(UUID.fromString(transfer.getToAccount().getAccountId())).build())
                .amount(transfer.getAmount())
                .status(transfer.getStatus().toString())
                .updatedAt(Instant.ofEpochSecond(transfer.getLastUpdate()))
                .build();
    }

    public static Transfer toDomain(TransferEntity transferEntity) {
        return Transfer.builder()
                .transferId(transferEntity.getId())
                .fromAccount(AccountMapper.toDomain(transferEntity.getFromAccount()))
                .toAccount(AccountMapper.toDomain(transferEntity.getToAccount()))
                .amount(transferEntity.getAmount())
                .status(TransferStatus.fromValue(transferEntity.getStatus()))
                .lastUpdate(transferEntity.getUpdatedAt().getEpochSecond())
                .build();
    }
}
