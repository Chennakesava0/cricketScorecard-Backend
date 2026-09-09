package com.vcube.CricketScorecard.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.CricketScorecard.enums.SeriesStatus;
import com.vcube.CricketScorecard.model.ApiSeries;
import com.vcube.CricketScorecard.service.ApiSeriesService;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/series")
public class ApiSeriesController {

	@Autowired
	ApiSeriesService apiSeriesService;
	
	@PostMapping("/save")
	public ApiSeries saveSeries(@RequestBody ApiSeries series) {
		return apiSeriesService.saveSeries(series);
	}
	
	@GetMapping
	public List <ApiSeries> getAllSeries(){
		return apiSeriesService.getAllSeries();
	}
	
	@GetMapping("/{id}")
	public ApiSeries getSeriesById(@PathVariable Integer id) {
		return apiSeriesService.getSeriesById(id);
	}
	
	@GetMapping("/status/{status}")
	public List<ApiSeries> getSeriesByStatus(@PathVariable SeriesStatus status){
		return apiSeriesService.getSeriesByStatus(status);
	}
	
	@GetMapping("/series-id/{seriesId}")
    public ApiSeries getSeriesBySeriesId(
            @PathVariable String seriesId) {

        return apiSeriesService.getSeriesBySeriesId(seriesId);
    }
	
	@PutMapping("/{id}")
	public ApiSeries updateSeries(@PathVariable Integer id,
			                      @RequestBody ApiSeries series) {
		return apiSeriesService.updateSeries(id, series);
	}
	
	@DeleteMapping("/{id}")
	public String deleteById(@PathVariable Integer id) {
		apiSeriesService.deleteById(id);
		return "Series Deleted Successfully";
	}
}
