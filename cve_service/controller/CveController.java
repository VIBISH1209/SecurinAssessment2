package com.vibish.cve_service.controller;

import com.vibish.cve_service.entity.CveService;
import com.vibish.cve_service.service.CveParserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController

public class CveController {

    private CveParserService service;
    public CveController(CveParserService service)
    {
        this.service=service;
    }

    @GetMapping("/test-cves")

    public String getAllCves()
    {

         return service.parseJson(0,1);
    }






        @GetMapping("/fetch")
        public ResponseEntity<String> fetchData(@RequestParam (defaultValue = "100") int resultsPerPage, @RequestParam( defaultValue = "0") int startIndex) {

        try
        {
            service.fetchAndSaveCves(resultsPerPage,startIndex);
            return ResponseEntity.ok("saved");
        }
        catch(Exception e)
        {
           return  ResponseEntity.status(404).body("not saved");
        }



        }
    }


