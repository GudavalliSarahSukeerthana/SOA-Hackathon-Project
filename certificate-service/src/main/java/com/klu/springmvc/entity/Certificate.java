package com.klu.springmvc.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "certificates")
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long applicationId;
    private Long studentId;
    private String certificateName;
    private String institutionName;
    private String certificateNumber;
    private LocalDate issueDate;
    private String status;
    private String certificateHash;

    public Certificate() {}

    public Certificate(Long applicationId, Long studentId, String certificateName,
            String institutionName, String certificateNumber, LocalDate issueDate,
            String status, String certificateHash) {
        this.applicationId = applicationId;
        this.studentId = studentId;
        this.certificateName = certificateName;
        this.institutionName = institutionName;
        this.certificateNumber = certificateNumber;
        this.issueDate = issueDate;
        this.status = status;
        this.certificateHash = certificateHash;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getApplicationId() { return applicationId; }
    public void setApplicationId(Long applicationId) { this.applicationId = applicationId; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public String getCertificateName() { return certificateName; }
    public void setCertificateName(String certificateName) { this.certificateName = certificateName; }

    public String getInstitutionName() { return institutionName; }
    public void setInstitutionName(String institutionName) { this.institutionName = institutionName; }

    public String getCertificateNumber() { return certificateNumber; }
    public void setCertificateNumber(String certificateNumber) { this.certificateNumber = certificateNumber; }

    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCertificateHash() { return certificateHash; }
    public void setCertificateHash(String certificateHash) { this.certificateHash = certificateHash; }
}
