package com.ceo.kataspringboot.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ParentDto extends AbstractDto {
    private String name;
    private String description;
    private List<ChildDto> children;

    private Long childrenCount;
}
