package com.vcube.CricketScorecard.dto;

import java.util.List;

import lombok.Data;

@Data
public class SeriesResponseDTO {

	private String apikey;
	
	private List<SeriesDTO> data;
}
