package com.vcube.CricketScorecard.model;

import java.time.LocalDate;

import com.vcube.CricketScorecard.enums.SeriesCategory;
import com.vcube.CricketScorecard.enums.SeriesFormat;
import com.vcube.CricketScorecard.enums.SeriesStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class ApiSeries {

    // Your database primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // CricAPI series ID
    @Column(name = "series_id", unique = true, nullable = false)
    private String seriesId;

    @Column(nullable = false)
    private String seriesName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeriesFormat seriesFormat;


    private String season;

    
    private LocalDate startDate;

   
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    private SeriesStatus status;
}