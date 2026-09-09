package com.vcube.CricketScorecard.dto;

import java.util.List;

import lombok.Data;

@Data
public class CricLiveResponseDTO {

	private Boolean success;
	
	private Integer count;
	
	private List<CricLiveMatchDTO> data;
	
}
