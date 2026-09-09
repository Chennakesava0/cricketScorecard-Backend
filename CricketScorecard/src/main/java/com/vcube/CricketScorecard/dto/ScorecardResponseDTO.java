package com.vcube.CricketScorecard.dto;

import lombok.Data;

@Data
public class ScorecardResponseDTO {

	private String apikey;
	
	private MatchScorecardDTO data;
}
