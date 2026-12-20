package com.rpgcrm.backend.repository;

import com.rpgcrm.backend.entity.CharacterClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import  java.util.Optional;

@Repository

public interface CharacterClassesRepository extends JpaRepository<CharacterClass, Long>{
    Optional<CharacterClass> findByCode(String code);
}
