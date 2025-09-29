package com.bank.domain.vo;

public enum TransferStatus {
    PENDING,
    COMPLETED,
    FAILED;

    public static TransferStatus fromValue(String status) {
        for (TransferStatus s : TransferStatus.values()) {
            if (s.name().equalsIgnoreCase(status)) {
                return s;
            }
        }
        throw new IllegalArgumentException("Unknown TransferStatus: " + status);
    }
}
