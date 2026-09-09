package com.vcube.CricketScorecard.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class SeriesDTO {

	private String id;
	
	private String name;
	
	private String startDate;
	
	private String endDate;
	
	@JsonProperty("odi")
	private Integer odiMatches;
	
	@JsonProperty("t20")
	private Integer t20Matches;
	
	@JsonProperty("test")
	private Integer testMatches;
	
	private Integer squad;
	
	private Integer matches;
	
	
}
