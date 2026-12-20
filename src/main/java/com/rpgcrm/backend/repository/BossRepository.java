package com.rpgcrm.backend.repository;

import com.rpgcrm.backend.entity.Boss;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository

public interface BossRepository extends JpaRepository<Boss, Long> {
    List<Boss> findAllByOrganizationIdAndStatus(Long organizationId, String status);
    List<Boss> findAllByGuildIdAndStatus(Long guildId, String status);
    List<Boss> findAllByDepartmentIdAndStatus(Long departmentId, String status);
}
