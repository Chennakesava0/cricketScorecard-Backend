package com.vcube.CricketScorecard.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.CricketScorecard.enums.SeriesStatus;
import com.vcube.CricketScorecard.model.ApiSeries;
import com.vcube.CricketScorecard.repository.ApiSeriesRepository;

@Service
public class ApiSeriesService {

    @Autowired
    private ApiSeriesRepository apiSeriesRepository;


    // Save series
    public ApiSeries saveSeries(ApiSeries series) {

        return apiSeriesRepository.save(series);
    }


    // Get all series
    public List<ApiSeries> getAllSeries() {

        return apiSeriesRepository.findAll();
    }


    // Get series by database ID
    public ApiSeries getSeriesById(Integer id) {

        return apiSeriesRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Series Not Found with id : " + id
                    )
                );
    }


    // Get series by status
    public List<ApiSeries> getSeriesByStatus(SeriesStatus status) {

        return apiSeriesRepository.findByStatus(status);
    }


    // Get series by CricAPI Series ID
    public ApiSeries getSeriesBySeriesId(String seriesId) {

        return apiSeriesRepository.findBySeriesId(seriesId)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Series Not Found with Series ID : " + seriesId
                    )
                );
    }


    // Update series
    public ApiSeries updateSeries(
            Integer id,
            ApiSeries series) {

        ApiSeries existingSeries =
                apiSeriesRepository.findById(id)
                        .orElseThrow(() ->
                            new RuntimeException(
                                "Series Not Found with id : " + id
                            )
                        );

        // CricAPI Series ID
        existingSeries.setSeriesId(series.getSeriesId());

        existingSeries.setSeriesName(series.getSeriesName());

        existingSeries.setSeriesFormat(series.getSeriesFormat());

        existingSeries.setSeason(series.getSeason());

        existingSeries.setStartDate(series.getStartDate());

        existingSeries.setEndDate(series.getEndDate());

        existingSeries.setStatus(series.getStatus());

        return apiSeriesRepository.save(existingSeries);
    }


    // Delete series
    public void deleteById(Integer id) {

        if (!apiSeriesRepository.existsById(id)) {

            throw new RuntimeException(
                "Series Not Found with id : " + id
            );
        }

        apiSeriesRepository.deleteById(id);
    }
}