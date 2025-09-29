package com.bank.application.ports.output;

import com.bank.domain.entity.Transfer;

public interface TransferOutputPort {
    Transfer saveTransfer(Transfer transfer);
    Transfer getTransferById(String transferId);
}
