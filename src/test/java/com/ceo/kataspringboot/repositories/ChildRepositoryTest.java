package com.ceo.kataspringboot.repositories;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ChildRepositoryTest {
    @Autowired
    private ChildRepository childRepository;

    @Test
    @DisplayName("Should test the insertion of the entity")
    void testInsert() {
        assertNotNull(childRepository.save(new com.ceo.kataspringboot.entities.ChildEntity()));
    }

}
