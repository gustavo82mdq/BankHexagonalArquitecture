package com.bank.infrastructure.adapters.output.jpa;

import com.bank.application.ports.output.TransferOutputPort;
import com.bank.domain.entity.Transfer;
import com.bank.infrastructure.adapters.output.jpa.mapper.TransferMapper;
import com.bank.infrastructure.adapters.output.jpa.repository.AccountRepository;
import com.bank.infrastructure.adapters.output.jpa.repository.TransferRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class TransferJdbcAdapter implements TransferOutputPort {

    private final TransferRepository transferRepository;
    private final AccountRepository accountRepository;

    public TransferJdbcAdapter(TransferRepository transferRepository, AccountRepository accountRepository) {
        this.transferRepository = transferRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    public Transfer saveTransfer(Transfer transfer) {
        var transferEntity = TransferMapper.toEntity(transfer);
        transferEntity.setFromAccount(accountRepository.findById(transferEntity.getFromAccount().getId()).orElse(null));
        transferEntity.setToAccount(accountRepository.findById(transferEntity.getToAccount().getId()).orElse(null));
        return TransferMapper.toDomain(transferRepository.save(transferEntity));
    }

    @Override
    public Transfer getTransferById(String transferId) {
        return transferRepository.findById(UUID.fromString(transferId))
                .map(TransferMapper::toDomain)
                .orElse(null);
    }
}
