package com.rpgcrm.backend.repository;

import com.rpgcrm.backend.entity.Guild;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository

public interface GuildRepository extends JpaRepository<Guild, Long>{
    List<Guild> findAllByOrganizationId(Long organizationId);
}
