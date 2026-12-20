package com.rpgcrm.backend.repository;

import com.rpgcrm.backend.entity.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface OrganizationRepository extends JpaRepository<Organization, Long>{
}
