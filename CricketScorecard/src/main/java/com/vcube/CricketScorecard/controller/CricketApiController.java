package com.vcube.CricketScorecard.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.CricketScorecard.dto.MatchInfoResponseDTO;
import com.vcube.CricketScorecard.dto.MatchResponseDTO;
import com.vcube.CricketScorecard.dto.ScorecardResponseDTO;
import com.vcube.CricketScorecard.dto.SeriesResponseDTO;
import com.vcube.CricketScorecard.service.CricketApiService;

@RestController
@CrossOrigin("*")
@RequestMapping("/cricket-api")
public class CricketApiController {

	@Autowired
	CricketApiService cricketApiService;
	
	// CURRENT MATCHES
	
	@GetMapping("/currentMatches")
	public MatchResponseDTO getCurrentMatches() {
		
		return cricketApiService.getCurrentMatches();
	}
	
	// SERIES
	
	@GetMapping("/series")
	public SeriesResponseDTO getSeries() {
		
		return cricketApiService.getSeries();
	}
	
	//MATCH INFO
	
	@GetMapping("/matchInfo/{matchId}")
	public MatchInfoResponseDTO getMatchInfo(@PathVariable String matchId) {
		
		return cricketApiService.getMatchInfo(matchId);
	}
	
	//SCORECARD 
	
	@GetMapping("/scorecard/{matchId}")
	public ScorecardResponseDTO getScorecard(
	        @PathVariable String matchId) {

	    return cricketApiService.getScorecard(matchId);
	}
	
}
