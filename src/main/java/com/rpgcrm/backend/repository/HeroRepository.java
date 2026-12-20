package com.rpgcrm.backend.repository;

import com.rpgcrm.backend.entity.Hero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository

public interface HeroRepository extends JpaRepository<Hero, Long>{
    Optional<Hero> findByUsername(String username);
    Optional<Hero> findByEmail(String email);
    List<Hero> findAllByGuildIdOrderByCurrentLevelDesc(Long guildId);
    List<Hero> findAllByDepartmentId(Long departmentId);

}
