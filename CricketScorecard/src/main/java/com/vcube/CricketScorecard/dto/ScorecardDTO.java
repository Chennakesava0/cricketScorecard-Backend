package com.vcube.CricketScorecard.dto;

import java.util.List;

import lombok.Data;

@Data
public class ScorecardDTO {

	private List<BattingDTO> batting;
	
	private List<BowlingDTO> bowling;
}
