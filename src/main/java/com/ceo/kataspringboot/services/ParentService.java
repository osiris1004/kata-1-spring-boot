package com.ceo.kataspringboot.services;

import com.ceo.kataspringboot.entities.ParentEntity;

import java.util.List;

public interface ParentService {
    ParentEntity createParent(ParentEntity parentEntity);
    ParentEntity getParentById(Long id);
    ParentEntity updateParent(ParentEntity parentEntity);
    void deleteParentById(Long id);
    void deleteParent(ParentEntity parentEntity);
    List<ParentEntity> fetchAll();
}
