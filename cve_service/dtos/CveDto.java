package com.vibish.cve_service.dtos;

import java.util.List;

public class CveDto {
    private String id;
    private String published;
    private String lastModified;
    private String vulnStatus;

    private List<DescriptionDto> descriptions;
    private MetricsDto metrics;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPublished() {
        return published;
    }

    public void setPublished(String published) {
        this.published = published;
    }

    public String getLastModified() {
        return lastModified;
    }

    public void setLastModified(String lastModified) {
        this.lastModified = lastModified;
    }

    public String getVulnStatus() {
        return vulnStatus;
    }

    public void setVulnStatus(String vulnStatus) {
        this.vulnStatus = vulnStatus;
    }

    public List<DescriptionDto> getDescriptions() {
        return descriptions;
    }

    public void setDescriptions(List<DescriptionDto> descriptions) {
        this.descriptions = descriptions;
    }

    public MetricsDto getMetrics() {
        return metrics;
    }

    public void setMetrics(MetricsDto metrics) {
        this.metrics = metrics;
    }
}
