package com.ceo.kataspringboot.dtos;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public abstract class AbstractDto {
    private Long id;
    private LocalDateTime creationDate;
    private LocalDateTime updateDate;
}
