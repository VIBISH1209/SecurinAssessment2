package com.vibish.cve_service.scheduler;

import com.vibish.cve_service.service.CveParserService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class CveScheduler

{
    private CveParserService service;

    public CveScheduler(CveParserService service)
    {
        this.service=service;
    }

    private  int  startIndex=0;

    private  final int responsePerPage=100;

    @Scheduled(fixedDelay = 5000)
    public void syncCves()
    {
        System.out.print("Started fetching");
        service.fetchAndSaveCves(responsePerPage,startIndex);
        startIndex+=100;
        System.out.print("finished fetching");
    }


}
