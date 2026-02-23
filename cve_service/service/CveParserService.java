package com.vibish.cve_service.service;

import com.vibish.cve_service.dtos.DescriptionDto;
import com.vibish.cve_service.dtos.NvdResponse;
import com.vibish.cve_service.dtos.VulnerabilityItem;
import com.vibish.cve_service.entity.CveService;
import com.vibish.cve_service.repository.CveRepo;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.vibish.cve_service.dtos.CveDto;

import java.time.LocalDateTime;

@Service
public class CveParserService {


    private CveRepo repo;
    public CveParserService(CveRepo repo)
    {
        this.repo=repo;
    }
private final String baseUrl="https://services.nvd.nist.gov/rest/json/cves/2.0";

    public String parseJson(int startIndex,int resultsPerPage)
    {
        String url=baseUrl+"?startIndex="+startIndex+"&resultsPerPage="+resultsPerPage;
        RestTemplate restTemplate=new RestTemplate();

        return restTemplate.getForObject(url,String.class);
    }





@PostConstruct

public void init()
{
    System.out.print("initialFetch");
    fetchAndSaveCves(100,0);
    System.out.print("initialFetchCompleted");
}


        public void fetchAndSaveCves(int resultsPerPage,int startIndex) {
        RestTemplate restTemplate=new RestTemplate();
        if(resultsPerPage==0) resultsPerPage=100;
            String url =
                    "https://services.nvd.nist.gov/rest/json/cves/2.0?resultsPerPage="+resultsPerPage+"&startIndex="+startIndex;

            NvdResponse response =
                    restTemplate.getForObject(url, NvdResponse.class);


            if (response == null || response.getVulnerabilities() == null) return;

            for (VulnerabilityItem vuln : response.getVulnerabilities()) {

                CveDto dto = vuln.getCve();
                if(repo.existsBycveId(dto.getId())) continue;

                CveService entity = mapToEntity(dto);


                repo.save(entity);
            }
        }
    private CveService mapToEntity(CveDto dto) {

        CveService cve = new CveService();

        cve.setCve_id(dto.getId());
        cve.setPublished(LocalDateTime.parse(dto.getPublished()));
        cve.setLastModified(LocalDateTime.parse(dto.getLastModified()));

        // ✅ Extract English description
        if (dto.getDescriptions() != null) {
            for (DescriptionDto d : dto.getDescriptions()) {
                if ("en".equals(d.getLang())) {
                    cve.setDescription(d.getValue());
                    break;
                }
            }
        }




        return cve;
    }

}


