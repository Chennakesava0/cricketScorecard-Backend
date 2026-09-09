package com.vcube.CricketScorecard.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class ScoreDTO {
	
	private String inning;

	@JsonProperty("r")
	private Integer runs;
	
	@JsonProperty("w")
	private Integer wickets;
	
	@JsonProperty("o")
	private Double overs;
	
	
}
