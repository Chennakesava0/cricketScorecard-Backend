package com.vcube.CricketScorecard.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class TeamInfoDTO {

	private String name;
	
	@JsonProperty("shortname")
	private String shortName;
	
	private String img;
}
