package com.vcube.CricketScorecard.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.CricketScorecard.model.ApiMatch;
import com.vcube.CricketScorecard.repository.ApiMatchRepository;

@Service
public class ApiMatchService {

    @Autowired
    private ApiMatchRepository apiMatchRepository;


    // Save match
    public ApiMatch saveMatch(ApiMatch match) {

        return apiMatchRepository.save(match);
    }


    // Get all matches
    public List<ApiMatch> getAllMatches() {

        return apiMatchRepository.findAll();
    }


    // Get match by database ID
    public ApiMatch getMatchById(Integer id) {

        return apiMatchRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Match Not Found with id : " + id
                    )
                );
    }


    // Get LIVE matches
    public List<ApiMatch> getLiveMatches() {

        return apiMatchRepository
                .findByMatchStartedAndMatchEnded(true, false);
    }


    // Get COMPLETED matches
    public List<ApiMatch> getCompletedMatches() {

        return apiMatchRepository
                .findByMatchEnded(true);
    }


    // Get UPCOMING matches
    public List<ApiMatch> getUpcomingMatches() {

        return apiMatchRepository
                .findByMatchStartedAndMatchEnded(false, false);
    }


    // Get match by CricAPI match ID
    public ApiMatch getMatchByApiKey(String apiMatchKey) {

        return apiMatchRepository
                .findByApiMatchKey(apiMatchKey)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Match Not Found with API key : "
                        + apiMatchKey
                    )
                );
    }


    // Update match
    public ApiMatch updateMatch(
            Integer id,
            ApiMatch match) {

        ApiMatch existing =
                apiMatchRepository.findById(id)
                    .orElseThrow(() ->
                        new RuntimeException(
                            "Match Not Found with id : " + id
                        )
                    );


        existing.setApiMatchKey(match.getApiMatchKey());


        existing.setTeam1Name(match.getTeam1Name());

        existing.setTeam2Name(match.getTeam2Name());

        existing.setVenue(match.getVenue());

        existing.setMatchDate(match.getMatchDate());

        existing.setMatchTime(match.getMatchTime());

        existing.setMatchFormat(match.getMatchFormat());

        // CricAPI descriptive status
        existing.setStatus(match.getStatus());

        // CricAPI match state
        existing.setMatchStarted(match.getMatchStarted());

        existing.setMatchEnded(match.getMatchEnded());


        return apiMatchRepository.save(existing);
    }


    // Delete match
    public void deleteById(Integer id) {

        if (!apiMatchRepository.existsById(id)) {

            throw new RuntimeException(
                "Match Not found with id : " + id
            );
        }

        apiMatchRepository.deleteById(id);
    }
}