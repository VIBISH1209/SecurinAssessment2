package com.vibish.cve_service.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class CveService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true,nullable = false)
    private String cveId;

    private LocalDateTime published;
    private LocalDateTime lastModified;

    private String status;

    @Column(length = 3000)
    private String description;

    private Double baseScoreV2;
    private Double baseScoreV3;

    public CveService(){}
    public CveService(int id, String cve_id, LocalDateTime published, LocalDateTime lastModified, String status, String description, Double baseScoreV2, Double baseScoreV3) {
        this.id = id;
        this.cveId = cve_id;
        this.published = published;
        this.lastModified = lastModified;
        this.status = status;
        this.description = description;
        this.baseScoreV2 = baseScoreV2;
        this.baseScoreV3 = baseScoreV3;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCve_id() {
        return cveId;
    }

    public void setCve_id(String cve_id) {
        cveId = cve_id;
    }

    public LocalDateTime getPublished() {
        return published;
    }

    public void setPublished(LocalDateTime published) {
        this.published = published;
    }

    public LocalDateTime getLastModified() {
        return lastModified;
    }

    public void setLastModified(LocalDateTime lastModified) {
        this.lastModified = lastModified;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getBaseScoreV2() {
        return baseScoreV2;
    }

    public void setBaseScoreV2(Double baseScoreV2) {
        this.baseScoreV2 = baseScoreV2;
    }

    public Double getBaseScoreV3() {
        return baseScoreV3;
    }

    public void setBaseScoreV3(Double baseScoreV3) {
        this.baseScoreV3 = baseScoreV3;
    }
}
