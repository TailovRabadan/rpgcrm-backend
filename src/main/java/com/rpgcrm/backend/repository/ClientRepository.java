package com.rpgcrm.backend.repository;

import com.rpgcrm.backend.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository

public interface ClientRepository extends JpaRepository<Client, Long>{
    List<Client> findAllByGuildId(Long guildId);
}
