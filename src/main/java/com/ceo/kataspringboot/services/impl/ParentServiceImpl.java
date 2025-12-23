package com.ceo.kataspringboot.services.impl;

import com.ceo.kataspringboot.entities.ParentEntity;
import com.ceo.kataspringboot.repositories.ChildRepository;
import com.ceo.kataspringboot.repositories.ParentRepository;
import com.ceo.kataspringboot.services.ParentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParentServiceImpl implements ParentService {
    @Autowired
    private ParentRepository parentRepository;
    @Autowired
    private ChildRepository childRepository;

    @Override
    public ParentEntity createParent(ParentEntity parentEntity) {
        return this.parentRepository.save(parentEntity);
    }

    @Override
    public ParentEntity getParentById(Long id) {
        return this.parentRepository.fetchParentById(id).orElse(null);
    }

    @Override
    public ParentEntity updateParent(ParentEntity parentEntity) {
        return this.parentRepository.save(parentEntity);
    }

    @Override
    public void deleteParentById(Long id) {
        this.parentRepository.deleteById(id);
    }

    @Override
    public void deleteParent(ParentEntity parentEntity) {
        this.parentRepository.delete(parentEntity);
    }

    @Override
    public List<ParentEntity> fetchAll() {
        return this.parentRepository.findAll();
    }
}
