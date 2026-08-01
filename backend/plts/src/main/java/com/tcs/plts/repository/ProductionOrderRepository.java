package com.tcs.plts.repository;

import com.tcs.plts.entity.ProductionOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductionOrderRepository extends JpaRepository<ProductionOrder, Long> {
    List<ProductionOrder> findByOrganizationId(Long orgId);
    List<ProductionOrder> findByFactoryId(Long factoryId);
    Optional<ProductionOrder> findByOrderNumber(String orderNumber);
}
