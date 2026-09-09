package com.vcube.CricketScorecard.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.CricketScorecard.dto.MatchResponseDTO;
import com.vcube.CricketScorecard.enums.MatchFormat;
import com.vcube.CricketScorecard.model.ApiMatch;
import com.vcube.CricketScorecard.repository.ApiMatchRepository;
import com.vcube.CricketScorecard.repository.ApiSeriesRepository;

@Service
public class ApiMatchSyncService {

    @Autowired
    private CricketApiService cricketApiService;

    @Autowired
    private ApiMatchRepository apiMatchRepository;
    
    @Autowired
    private ApiSeriesRepository apiSeriesRepository;


    public void syncCurrentMatches() {

     
        MatchResponseDTO response =
                cricketApiService.getCurrentMatches();


        if (response == null) {
            return;
        }


        if (response.getData() == null ||
            response.getData().isEmpty()) {

            return;
        }


        response.getData().forEach(match -> {

            String apiMatchKey =
                    match.getId();


            if (apiMatchKey == null ||
                apiMatchKey.isBlank()) {

                return;
            }
            
            

            if (match.getTeams() == null ||
                match.getTeams().size() < 2) {

                return;
            }


            ApiMatch existingMatch =
                    apiMatchRepository
                            .findByApiMatchKey(apiMatchKey)
                            .orElse(null);


            LocalDate matchDate = null;

            if (match.getDate() != null &&
                !match.getDate().isBlank()) {

                try {

                    matchDate =
                            LocalDate.parse(
                                    match.getDate()
                            );

                } catch (Exception e) {

                    System.out.println(
                            "Invalid match date: "
                            + match.getDate()
                    );
                }
            }


            LocalTime matchTime = null;

            if (match.getDateTimeGMT() != null &&
                !match.getDateTimeGMT().isBlank()) {

                try {

                    LocalDateTime dateTime =
                            LocalDateTime.parse(
                                    match.getDateTimeGMT()
                            );

                    matchTime =
                            dateTime.toLocalTime();

                } catch (Exception e) {

                    System.out.println(
                            "Invalid dateTimeGMT: "
                            + match.getDateTimeGMT()
                    );
                }
            }


            MatchFormat matchFormat =
                    determineMatchFormat(
                            match.getMatchType()
                    );


            if (existingMatch == null) {

                ApiMatch newMatch =
                        new ApiMatch();


                // CricAPI match ID
                newMatch.setApiMatchKey(apiMatchKey);
                

                // Teams
                newMatch.setTeam1Name(match.getTeams().get(0));

                newMatch.setTeam2Name(match.getTeams().get(1));


                // Venue
                newMatch.setVenue(match.getVenue());


                // Date
                newMatch.setMatchDate(matchDate);


                // Time
                newMatch.setMatchTime(matchTime);


                // Format
                newMatch.setMatchFormat(matchFormat);


                // CricAPI status
                newMatch.setStatus(match.getStatus());
                
                newMatch.setMatchStarted(match.getMatchStarted());

                newMatch.setMatchEnded(match.getMatchEnded());


                apiMatchRepository.save(newMatch);
            }


            else {
            	

                // Update teams
                existingMatch.setTeam1Name(
                        match.getTeams().get(0)
                );

                existingMatch.setTeam2Name(
                        match.getTeams().get(1)
                );


                // Update venue
                existingMatch.setVenue(
                        match.getVenue()
                );


                // Update date
                if (matchDate != null) {

                    existingMatch.setMatchDate(
                            matchDate
                    );
                }


                // Update time
                if (matchTime != null) {

                    existingMatch.setMatchTime(
                            matchTime
                    );
                }


                // Update format
                if (matchFormat != null) {

                    existingMatch.setMatchFormat(
                            matchFormat
                    );
                }


                // IMPORTANT:
                // CricAPI status can change
                //
                // Example:
                //
                // Upcoming
                //      ↓
                // Live
                //      ↓
                // Completed
                //
                // But the actual CricAPI value
                // is a descriptive String.

                existingMatch.setStatus(
                        match.getStatus()
                );
                
                existingMatch.setMatchStarted(
                	    match.getMatchStarted()
                	);

                	existingMatch.setMatchEnded(
                	    match.getMatchEnded()
                	);


                apiMatchRepository.save(
                        existingMatch
                );
            }

        });
    }


    private MatchFormat determineMatchFormat(
            String matchType) {

        if (matchType == null ||
            matchType.isBlank()) {

            return null;
        }


        switch (matchType.toLowerCase()) {

            case "t20":
                return MatchFormat.T20;

            case "odi":
                return MatchFormat.ODI;

            case "test":
                return MatchFormat.TEST;

            default:
                return null;
        }
    }
}