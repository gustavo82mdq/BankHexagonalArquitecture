package com.bank.application.ports.input;

import com.bank.application.ports.output.TransferOutputPort;
import com.bank.application.usecases.AccountUseCase;
import com.bank.application.usecases.TransferUseCase;
import com.bank.domain.entity.Transfer;
import com.bank.domain.vo.TransferStatus;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.util.UUID;

@Component
public class TransferInputPort implements TransferUseCase {

    private final AccountUseCase accountUseCase;
    private final TransferOutputPort transferOutputPort;

    public TransferInputPort(AccountUseCase accountUseCase, TransferOutputPort transferOutputPort) {
        this.accountUseCase = accountUseCase;
        this.transferOutputPort = transferOutputPort;
    }

    @Override
    @Transactional
    public Transfer createTransfer(String fromAccountId, String toAccountId, double amount) {
        var fromAccount = accountUseCase.getAccountById(fromAccountId);
        var toAccount = accountUseCase.getAccountById(toAccountId);

        if (fromAccount == null || toAccount == null) {
            throw new IllegalArgumentException("Invalid account ID");
        }

        var transfer = Transfer.builder()
                .fromAccount(fromAccount)
                .toAccount(toAccount)
                .amount(amount)
                .transferId(UUID.randomUUID())
                .status(TransferStatus.PENDING)
                .lastUpdate(LocalDate.now().toEpochSecond(LocalTime.now(), ZoneOffset.ofHours(-3)))
                .build();

        transfer = transferOutputPort.saveTransfer(transfer);

        if (fromAccount.getBalance() < amount) {
            transfer.setStatus(TransferStatus.FAILED);
            transferOutputPort.saveTransfer(transfer);

            throw new IllegalArgumentException("Insufficient funds");
        }

        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);

        accountUseCase.saveAccount(fromAccount);
        accountUseCase.saveAccount(toAccount);

        transfer.setStatus(TransferStatus.COMPLETED);
        transfer = transferOutputPort.saveTransfer(transfer);

        return transfer;
    }

    @Override
    public Transfer getTransferById(String transferId) {
        return transferOutputPort.getTransferById(transferId);
    }
}
