package com.vcube.CricketScorecard.dto;

import java.util.List;

import lombok.Data;

@Data
public class MatchResponseDTO {

	private String apikey;
	
	private List<MatchDTO> data;
}
