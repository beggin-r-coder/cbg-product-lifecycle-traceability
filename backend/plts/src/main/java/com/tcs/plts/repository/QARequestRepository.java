package com.tcs.plts.repository;

import com.tcs.plts.entity.QARequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface QARequestRepository extends JpaRepository<QARequest, Long> {
    List<QARequest> findByOrganizationId(Long orgId);
}
