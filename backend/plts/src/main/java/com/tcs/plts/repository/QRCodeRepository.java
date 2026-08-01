package com.tcs.plts.repository;

import com.tcs.plts.entity.QRCodeData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface QRCodeRepository extends JpaRepository<QRCodeData, Long> {
    Optional<QRCodeData> findByQrCodeId(String qrCodeId);
    Optional<QRCodeData> findByBatchNumber(String batchNumber);
}
