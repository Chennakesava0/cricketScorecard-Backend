package com.vcube.CricketScorecard.scheduler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.vcube.CricketScorecard.service.ApiMatchSyncService;
import com.vcube.CricketScorecard.service.ApiSeriesSyncService;

@Component
public class CricketApiScheduler {

    @Autowired
    private ApiMatchSyncService apiMatchSyncService;

    @Autowired
    private ApiSeriesSyncService apiSeriesSyncService;

    // Match sync: every 1 hour
    @Scheduled(initialDelay = 5000, fixedRate = 3600000)
    public void syncMatches() {

        System.out.println("Syncing matches...");

        apiMatchSyncService.syncCurrentMatches();
    }

    // Series sync: every 6 hours
    @Scheduled(initialDelay = 10000, fixedRate = 21600000)
    public void syncSeries() {

        System.out.println("Syncing series...");

        apiSeriesSyncService.syncSeries();
    }
}