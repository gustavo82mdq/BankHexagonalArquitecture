package com.bank.domain.entity;

import com.bank.domain.vo.TaxIdentifierType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Holder {
    private final TaxIdentifierType taxIdentifierType;
    private final String taxIdentifierValue;
    private final String name;
    private final String lastName;
}
