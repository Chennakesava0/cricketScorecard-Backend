package com.vcube.CricketScorecard.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class CricLiveTeamDTO {

	private Long id;
	
	private String name;
	
	@JsonProperty("full_name")
	private String fullName;
	
	@JsonProperty("image_id")
	private Long imageId;
	
	private String score;
	
	private List<CricLiveInningsDTO> innings;
	
	
	
}
