package com.bank.domain.vo;

public enum TaxIdentifierType {
    CUIT, //ARG
    RUT, //CHL
    NIF, //ESP
    CPF; //BRA

    public static TaxIdentifierType fromValue(String value) {
        for (TaxIdentifierType type : TaxIdentifierType.values()) {
            if (type.name().equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown TaxIdentifierType: " + value);
    }
}
