package com.bank.application.usecases;

import com.bank.domain.entity.Transfer;

public interface TransferUseCase {
    Transfer createTransfer(String fromAccountId, String toAccountId, double amount);
    Transfer getTransferById(String transferId);
}
