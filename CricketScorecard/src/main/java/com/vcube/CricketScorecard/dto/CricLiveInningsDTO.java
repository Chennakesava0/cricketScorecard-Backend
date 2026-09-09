package com.vcube.CricketScorecard.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class CricLiveInningsDTO {

	@JsonProperty("innings_id")
	private Integer inningsId;
	
	private Integer runs;
	
	private Integer wickets;
	
	private Double overs;
	
	@JsonProperty("run_rate")
	private String runRate;
	
	@JsonProperty("balls_left")
	private Integer ballsLeft;
	
	private Integer target;
	
	@JsonProperty("required_run_rate")
	private String requiredRunRate;
	
	@JsonProperty("is_declared")
	private Boolean declared;
	
	@JsonProperty("is_following_on")
	private Boolean followingOn;
	
	
	
	
	
}
