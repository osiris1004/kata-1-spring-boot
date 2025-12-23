package com.ceo.kataspringboot.services;

import com.ceo.kataspringboot.entities.ParentEntity;
import com.ceo.kataspringboot.repositories.ChildRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ParentServiceTest {
    @Autowired
    private ParentService parentService;
    @Autowired
    private ChildRepository childRepository;

    @Test
    @DisplayName("Should be able to create a parent")
    void should_create_parent() {
        var parentEntity = new ParentEntity();

        parentEntity.setName("My super parent");
        parentEntity.setDescription("I'm freshly created");

        assertNull(parentEntity.getId());

        parentEntity = this.parentService.createParent(parentEntity);

        assertNotNull(parentEntity.getId());
        assertNotNull(parentEntity.getChildren());
        assertTrue(parentEntity.getChildren().isEmpty());
    }

    /*@Test
    @DisplayName("Should get a parent from the data inserted")
    void should_get_parent_from_data_populated() {
        var parent = this.parentService.getParentById(1L);

        assertNotNull(parent);
        assertEquals("parent 1", parent.getName());
        assertEquals("", parent.getDescription());
        assertNotNull(parent.getChildren());
        assertTrue(parent.getChildren().isEmpty());
    }*/

    @Test
    @DisplayName("Should update a parent")
    void should_update_parent() {
        var parent = this.parentService.getParentById(1L);

        assertNotNull(parent);

        parent.setName("Updated parent");
        parent.setDescription("Updated description");

        this.parentService.updateParent(parent);

        var updatedParent = this.parentService.getParentById(1L);
        assertEquals("Updated parent", updatedParent.getName());
        assertEquals("Updated description", updatedParent.getDescription());
    }

    /*@Test
    @DisplayName("Should delete a parent")
    void should_delete_parent() {
        var parent = this.parentService.getParentById(1L);
        assertNotNull(parent);
        this.parentService.deleteParent(parent);

        var deletedParent = this.parentService.getParentById(1L);
        assertNull(deletedParent);
    }*/

    //@TODO : uncomment this test and wee what happen
    /*@Test
    @DisplayName("Should save parent and children")
    void should_save_parent_and_children() {
        var parent = new ParentEntity();
        parent.setName("Parent with children");
        parent.setDescription("Description");

        var child = new ChildEntity();
        child.setAge(1);
        child.setChildName("Child 1");
        child.setParent(parent);

        parent.getChildren().add(child);
        this.parentService.createParent(parent);

        assertNotNull(child);
        assertNotNull(child.getId());

        var parentWithChildren = this.parentService.getParentById(parent.getId());

        assertNotNull(parentWithChildren);
        assertNotNull(parentWithChildren.getChildren());
        assertFalse(parentWithChildren.getChildren().isEmpty());
        assertEquals(1, parentWithChildren.getChildren().size());
        assertEquals(child, parentWithChildren.getChildren().get(0));
    }*/

}
