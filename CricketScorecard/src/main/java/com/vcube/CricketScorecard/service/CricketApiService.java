package com.vcube.CricketScorecard.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.vcube.CricketScorecard.dto.MatchInfoResponseDTO;
import com.vcube.CricketScorecard.dto.MatchResponseDTO;
import com.vcube.CricketScorecard.dto.ScorecardResponseDTO;
import com.vcube.CricketScorecard.dto.SeriesResponseDTO;



@Service
public class CricketApiService {

	@Autowired
	 private RestTemplate restTemplate;
	
	 @Value("${cricapi.base-url}")
	    private String baseUrl;

	    @Value("${cricapi.api-key}")
	    private String apiKey;
	    
	    //CURRENT MATCHES
	    
	    public MatchResponseDTO getCurrentMatches() {
	    	
	    	 String url = baseUrl + "/currentMatches?apikey=" + apiKey + "&offset=0";
	    	 
	    	 MatchResponseDTO response = 
	    			 restTemplate.getForObject(url, MatchResponseDTO.class);
	    	 
	    	 return response;
	    	
	    }
	    
	    //For SERIES ....
	    
	    public SeriesResponseDTO getSeries() {
	    	
	    	String url = baseUrl + "/series?apikey=" + apiKey+ "&offset=0";
	    	
	    	return restTemplate.getForObject(url, SeriesResponseDTO.class);
	    }
	    
	    //MATCH INFO.....
	    
	    public MatchInfoResponseDTO getMatchInfo(String apiMatchKey) {
	    	
	    	String url = baseUrl  + "/match_info?apikey=" + apiKey+ "&id=" + apiMatchKey;
	    	
	    	return restTemplate.getForObject(url, MatchInfoResponseDTO.class);
	    }
	    
	    // SCORECARD 
	    
	    public ScorecardResponseDTO getScorecard(String apiMatchKey) {

	        String url = baseUrl
	                + "/match_scorecard?apikey="
	                + apiKey
	                + "&id="
	                + apiMatchKey;

	        return restTemplate.getForObject(
	                url,
	                ScorecardResponseDTO.class
	        );
	    }
	    
	    
}
