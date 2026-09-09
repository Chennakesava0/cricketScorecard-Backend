package com.vcube.CricketScorecard.model;

import java.time.LocalDate;
import java.time.LocalTime;

import com.vcube.CricketScorecard.enums.MatchFormat;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class ApiMatch {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer apiMatchId;
	
	// Match Id from Cricket API
    @Column(unique = true)
    private String apiMatchKey;
    
    
    @Column(nullable = false)
    private String team1Name;
    
    @Column(nullable = false)
    private String team2Name;
    
    private String venue;
    
    private LocalDate matchDate;
    
    private LocalTime matchTime;
    
    @Enumerated(EnumType.STRING)
    private MatchFormat matchFormat;
    
    private String status;
    
    private Boolean matchStarted;

    private Boolean matchEnded;

}
