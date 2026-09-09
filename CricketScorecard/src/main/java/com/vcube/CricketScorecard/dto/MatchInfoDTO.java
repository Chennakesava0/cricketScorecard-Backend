package com.vcube.CricketScorecard.dto;

import java.util.List;

import lombok.Data;

@Data
public class MatchInfoDTO {

	private String id;
	
	private String name;
	
	private String matchType;
	
	private String status;
	
	private String venue;
	
	private String date;
	
	private String dateTimeGMT;
	
	private List<String> teams;
	
	private List<TeamInfoDTO> teamInfo;
	
	private List<ScoreDTO> score;
	
	private String tossWinner;
	
	private String tossChoice;
	
	private String matchWinner;
	
	private String series_id;
	
	private Boolean hasSquad;
	
	private Boolean matchStarted;
	
	private Boolean matchEnded;
	
	
	
	
}
