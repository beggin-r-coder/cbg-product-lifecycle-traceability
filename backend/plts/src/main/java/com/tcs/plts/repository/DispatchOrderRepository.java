package com.tcs.plts.repository;

import com.tcs.plts.entity.DispatchOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DispatchOrderRepository extends JpaRepository<DispatchOrder, Long> {
    List<DispatchOrder> findByOrganizationId(Long orgId);
}
