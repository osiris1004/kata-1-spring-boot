package com.ceo.kataspringboot.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@Setter
public abstract class AbstractEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequence_generator")
    @SequenceGenerator(name = "sequence_generator", sequenceName = "sequence_generator", allocationSize = 1, initialValue = 20)
    @Column(name = "id")
    private Long id;

    @Column(name = "creation_date")
    private LocalDateTime creationDate;

    @Column(name = "update_date")
    private LocalDateTime updateDate;

    @PrePersist
    public void prePersist() {
        if(this.creationDate == null) {
            this.creationDate = LocalDateTime.now();
        }
    }

    @PreUpdate
    public void preUpdate() {
        if(this.creationDate != null) {
            this.updateDate = LocalDateTime.now();
        }
    }
}
