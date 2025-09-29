package com.bank.domain.entity;

import com.bank.domain.vo.TransferStatus;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class Transfer {
    private final UUID transferId;
    private final Account fromAccount;
    private final Account toAccount;
    private final double amount;
    private TransferStatus status;
    private long lastUpdate;
}
