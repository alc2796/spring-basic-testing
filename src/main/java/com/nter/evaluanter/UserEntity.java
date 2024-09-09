package com.nter.evaluanter;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Builder
@Getter
@Setter
public class UserEntity {
    private Integer id;
    private String name;
    private Date birthDate;
    private Address address;
}
