package com.vcube.CricketScorecard.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class MatchDTO {

	private String id;
	
	 @JsonProperty("series_id")
	 private String seriesId;
	
	private String name;
	
	private String matchType;
	
	private String status;
	
	private String venue;
	
	private String date;
	
	private String dateTimeGMT;
	
	private List<String> teams;
	
	private List<TeamInfoDTO> teamInfo;
	
	private List<ScoreDTO> score;
	
	private Boolean matchStarted;
	
	private Boolean matchEnded;
}
