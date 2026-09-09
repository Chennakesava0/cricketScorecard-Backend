package com.vcube.CricketScorecard.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class BattingDTO {

	private PlayerDTO batsman;
	
	private String dismissal;
	
	private PlayerDTO bowler;
	
	private PlayerDTO catcher;
	
	@JsonProperty("dismissal-text")
	private String dismissalText;
	
	@JsonProperty("r")
	private Integer runs;
	
	@JsonProperty("b")
	private Integer balls;
	
	@JsonProperty("4s")
	private Integer fours;
	
	@JsonProperty("6s")
	private Integer sixes;
	
	@JsonProperty("sr")
	private Double strikeRate;
	
	
}
