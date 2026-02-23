package com.vibish.cve_service.dtos;


import java.util.List;

public class NvdResponse {

    private List<VulnerabilityItem> vulnerabilities;

    public List<VulnerabilityItem> getVulnerabilities() {
        return vulnerabilities;
    }

    public void setVulnerabilities(List<VulnerabilityItem> vulnerabilityItemsList) {
        this.vulnerabilities = vulnerabilityItemsList;
    }
}
