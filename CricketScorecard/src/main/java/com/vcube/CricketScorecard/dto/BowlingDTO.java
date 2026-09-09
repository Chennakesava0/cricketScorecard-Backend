package com.vcube.CricketScorecard.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class BowlingDTO {

	private PlayerDTO bowler;
	
	@JsonProperty("o")
	private Double overs;
	
	@JsonProperty("m")
	private Integer maidens;
	
	@JsonProperty("r")
	private Integer runs;
	
	@JsonProperty("w")
	private Integer wickets;
	
	@JsonProperty("nb")
	private Integer noBalls;
	
	@JsonProperty("wd")
	private Integer wides;
	
	@JsonProperty("eco")
	private Double economy;
	
	
}
