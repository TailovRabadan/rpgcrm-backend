package com.rpgcrm.backend.repository;

import com.rpgcrm.backend.entity.TreasuryRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository

public interface TreasuryRequestRepository extends JpaRepository<TreasuryRequest, Long>{
    List<TreasuryRequest> findAllByGuildIdOrderByCreatedAtDesc(Long guildId);
    List<TreasuryRequest> findAllByGuildIdAndStatus(Long guildId, String status);
}
