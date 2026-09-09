package com.vcube.CricketScorecard.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.CricketScorecard.model.ApiMatch;

public interface ApiMatchRepository extends JpaRepository<ApiMatch, Integer> {

    Optional<ApiMatch> findByApiMatchKey(String apiMatchKey);

    List<ApiMatch> findByMatchEnded(Boolean matchEnded);

    List<ApiMatch> findByMatchStartedAndMatchEnded(
            Boolean matchStarted,
            Boolean matchEnded
    );
}