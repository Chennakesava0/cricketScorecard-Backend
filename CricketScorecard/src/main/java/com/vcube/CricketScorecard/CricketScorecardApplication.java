package com.vcube.CricketScorecard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class CricketScorecardApplication {

	public static void main(String[] args) {
		SpringApplication.run(CricketScorecardApplication.class, args);
	}

}
