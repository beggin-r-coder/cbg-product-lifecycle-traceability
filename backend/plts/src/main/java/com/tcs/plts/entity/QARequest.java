package com.tcs.plts.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "qa_requests")
public class QARequest extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String requestNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "batch_id")
    private ProductBatch productBatch;

    private Long qaPartnerId;
    private String qaPartnerName;

    @Enumerated(EnumType.STRING)
    private QAStatus status = QAStatus.PENDING;

    @Column(length = 2000)
    private String inspectionNotes;

    private String certificateUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id")
    private Organization organization;

    public enum QAStatus {
        PENDING, ACCEPTED, PASSED, FAILED
    }

    public QARequest() {}

    public String getRequestNumber() { return requestNumber; }
    public void setRequestNumber(String requestNumber) { this.requestNumber = requestNumber; }

    public ProductBatch getProductBatch() { return productBatch; }
    public void setProductBatch(ProductBatch productBatch) { this.productBatch = productBatch; }

    public Long getQaPartnerId() { return qaPartnerId; }
    public void setQaPartnerId(Long qaPartnerId) { this.qaPartnerId = qaPartnerId; }

    public String getQaPartnerName() { return qaPartnerName; }
    public void setQaPartnerName(String qaPartnerName) { this.qaPartnerName = qaPartnerName; }

    public QAStatus getStatus() { return status; }
    public void setStatus(QAStatus status) { this.status = status; }

    public String getInspectionNotes() { return inspectionNotes; }
    public void setInspectionNotes(String inspectionNotes) { this.inspectionNotes = inspectionNotes; }

    public String getCertificateUrl() { return certificateUrl; }
    public void setCertificateUrl(String certificateUrl) { this.certificateUrl = certificateUrl; }

    public Organization getOrganization() { return organization; }
    public void setOrganization(Organization organization) { this.organization = organization; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private QARequest qa = new QARequest();
        public Builder requestNumber(String num) { qa.setRequestNumber(num); return this; }
        public Builder productBatch(ProductBatch b) { qa.setProductBatch(b); return this; }
        public Builder qaPartnerId(Long id) { qa.setQaPartnerId(id); return this; }
        public Builder qaPartnerName(String name) { qa.setQaPartnerName(name); return this; }
        public Builder status(QAStatus status) { qa.setStatus(status); return this; }
        public Builder inspectionNotes(String notes) { qa.setInspectionNotes(notes); return this; }
        public Builder certificateUrl(String url) { qa.setCertificateUrl(url); return this; }
        public Builder organization(Organization org) { qa.setOrganization(org); return this; }
        public QARequest build() { return qa; }
    }
}
