package com.vcube.CricketScorecard.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.CricketScorecard.enums.SeriesStatus;
import com.vcube.CricketScorecard.model.ApiSeries;

public interface ApiSeriesRepository extends JpaRepository<ApiSeries, Integer> {

	List<ApiSeries> findByStatus(SeriesStatus status);
	
	 Optional<ApiSeries> findBySeriesId(String apiSeriesId);
}
