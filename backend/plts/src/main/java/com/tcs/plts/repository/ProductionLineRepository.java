package com.tcs.plts.repository;

import com.tcs.plts.entity.ProductionLine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductionLineRepository extends JpaRepository<ProductionLine, Long> {
    List<ProductionLine> findByOrganizationId(Long orgId);
    List<ProductionLine> findByFactoryId(Long factoryId);
}
