package com.ceo.kataspringboot.repositories;

import com.ceo.kataspringboot.entities.ParentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParentRepository extends JpaRepository<ParentEntity, Long> {
    //Any other possibilities to make it ?
    @Query("select e from ParentEntity e where e.id = :id")
    Optional<ParentEntity> fetchParentById(@Param("id") Long id);
}
