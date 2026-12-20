package com.rpgcrm.backend.repository;

import com.rpgcrm.backend.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository

public interface DepartmentRepository extends JpaRepository<Department, Long> {
    List<Department> findAllByGuildId(Long guildId);
}
