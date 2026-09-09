package com.vcube.CricketScorecard.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class CricLiveMatchDTO {

	
	@JsonProperty("match_id")
	private Long matchId;
	
	@JsonProperty("series_id")
	private Long seriesId;
	
	@JsonProperty("series_name")
	private String seriesName;
	
	@JsonProperty("match_desc")
	private String matchDesc;
	
	private String title;
	
	private String format;
	
	@JsonProperty("match_type")
	private String matchType;
	
	private String date;
	
	@JsonProperty("end_date")
	private String endDate;
	
	private String venue;
	
	@JsonProperty("venue_timezone")
	private String venueTimezone;
	
	@JsonProperty("venue_id")
	private Long venueId;
	
	@JsonProperty("status_detail")
	private String statusDetail;
	
	@JsonProperty("short_status")
	private String shortStatus;
	
	private String state;
	
	@JsonProperty("is_time_announced")
	private Boolean timeAnnounced;
	
	private String slug;
	
	@JsonProperty("first_team")
	private CricLiveTeamDTO firstTeam;
	
	@JsonProperty("second_team")
	private CricLiveTeamDTO secondTeam;
	
	private String status;
	
}
