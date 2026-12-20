package com.rpgcrm.backend.repository;

import com.rpgcrm.backend.entity.Quest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository

public interface QuestRepository extends JpaRepository<Quest, Long>{
    List<Quest> findAllByDepartmentId(Long departmentId);
    List<Quest> findAllByDepartmentIdAndStatus(Long departmentId, String status);
    List<Quest> findAllByHeroId(Long heroId);
    List<Quest> findAllByBossId(Long bossId);
}
