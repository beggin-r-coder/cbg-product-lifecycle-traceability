package com.tcs.plts.repository;

import com.tcs.plts.entity.AwardedPurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AwardedPurchaseOrderRepository extends JpaRepository<AwardedPurchaseOrder, Long> {
    List<AwardedPurchaseOrder> findByOrganizationId(Long orgId);
}
