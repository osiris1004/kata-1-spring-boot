package com.ceo.kataspringboot.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "children")
@Getter
@Setter
public class ChildEntity extends AbstractEntity {
    @Column(name = "child_name")
    private String childName;

    @Column(name  = "age")
    private Integer age;

    @ManyToOne
    @JoinColumn(name = "parent_id")
    private ParentEntity parent;
}
