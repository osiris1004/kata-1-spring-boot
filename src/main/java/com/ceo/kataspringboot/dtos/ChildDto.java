package com.ceo.kataspringboot.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChildDto extends AbstractDto {
    private String childName;
    private Integer age;
}
