package com.vibish.cve_service.dtos;

import java.util.List;

public class MetricsDto {

    private List<CvssV2Dto> cvssMetricV2;
    private List<CvssV3Dto> cvssMetricV31;

    public List<CvssV2Dto> getCvssMetricV2() {
        return cvssMetricV2;
    }

    public void setCvssMetricV2(List<CvssV2Dto> cvssMetricV2) {
        this.cvssMetricV2 = cvssMetricV2;
    }

    public List<CvssV3Dto> getCvssMetricV31() {
        return cvssMetricV31;
    }

    public void setCvssMetricV31(List<CvssV3Dto> cvssMetricV31) {
        this.cvssMetricV31 = cvssMetricV31;
    }
}
