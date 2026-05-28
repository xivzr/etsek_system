package com.WS101.etsek_system.model;

import jakarta.persistence.*;

@Entity
@Table(name = "document_requests")
public class DocumentRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String documentType;   // TOR, Certificate, ID Replacement
    private String department;     // Registrar, Accounting, Student Affairs
    private String details;
    private String status;         // PENDING / PROCESSING / READY / COMPLETED / REJECTED
    private String estimatedTime;
    private String submittedBy;    // studentId
    private String dateSubmitted;  // ✅ THIS FIELD EXISTS

    // Constructors
    public DocumentRequest() {}

    // ✅ ADD THIS — GETTER + SETTER FOR dateSubmitted
    public String getDateSubmitted() {
        return dateSubmitted;
    }

    public void setDateSubmitted(String dateSubmitted) {
        this.dateSubmitted = dateSubmitted;
    }

    // ✅ ALL YOUR OTHER GETTERS & SETTERS (keep these!)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDocumentType() { return documentType; }
    public void setDocumentType(String documentType) { this.documentType = documentType; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getEstimatedTime() { return estimatedTime; }
    public void setEstimatedTime(String estimatedTime) { this.estimatedTime = estimatedTime; }

    public String getSubmittedBy() { return submittedBy; }
    public void setSubmittedBy(String submittedBy) { this.submittedBy = submittedBy; }
}