package com.tcs.plts.repository;

import com.tcs.plts.entity.PartnerNetwork;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PartnerNetworkRepository extends JpaRepository<PartnerNetwork, Long> {
    List<PartnerNetwork> findByOrganizationId(Long orgId);
    List<PartnerNetwork> findByOrganizationIdAndPartnerType(Long orgId, PartnerNetwork.PartnerType type);
}
