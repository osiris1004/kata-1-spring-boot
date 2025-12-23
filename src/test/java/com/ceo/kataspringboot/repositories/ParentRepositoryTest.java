package com.ceo.kataspringboot.repositories;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_CLASS)
class ParentRepositoryTest {
    @Autowired
    private ParentRepository parentRepository;


    @Test
    @DisplayName("Database should be populated")
    void testDatabasePopulated() {
        var parents = parentRepository.findAll();

        assertNotNull(parents);
        assertFalse(parents.isEmpty());
        assertEquals(8, parents.size());
    }

    @Test
    @DisplayName("Should delete all parents")
    void testDeleteAll() {
        parentRepository.deleteAll();
        var parents = parentRepository.findAll();
        assertTrue(parents.isEmpty());
    }

}
