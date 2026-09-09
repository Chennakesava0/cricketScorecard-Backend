package com.vcube.CricketScorecard.dto;

import lombok.Data;

@Data
public class MatchInfoResponseDTO {

	private String apikey;
	
	private MatchInfoDTO data;
	
	private String status;
}
