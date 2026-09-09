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

import com.vcube.CricketScorecard.model.ApiMatch;
import com.vcube.CricketScorecard.service.ApiMatchService;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/matches")
public class ApiMatchController {

	@Autowired
	ApiMatchService apiMatchService;
	
	@PostMapping("/save")
	public ApiMatch saveMatch(@RequestBody ApiMatch match) {
		return apiMatchService.saveMatch(match);
	}
	
	@GetMapping
	public List<ApiMatch> getAllMatches(){
		return apiMatchService.getAllMatches();
	}
	
	@GetMapping("/{id}")
	public ApiMatch getMatchById(@PathVariable Integer id){
		return apiMatchService.getMatchById(id);
	}
	
	
	@GetMapping("/api-key/{apiMatchKey}")
	public ApiMatch getMatchByApiKey(@PathVariable String apiMatchKey) {
	    return apiMatchService.getMatchByApiKey(apiMatchKey);
	}
	
	@PutMapping("/{id}")
	public ApiMatch updateMatch(@PathVariable Integer id, @RequestBody ApiMatch match) {
		
		return apiMatchService.updateMatch(id, match);
	}
	
	@DeleteMapping("/{id}")
	public String deleteById(@PathVariable Integer id) {
		
		apiMatchService.deleteById(id);
		
		return "Api Match Deleted Successfully";
	}
}
