package com.nter.evaluanter;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class Address {
    private String addressName;
    private Long postalCode;
    private Integer addressNumber;
}
