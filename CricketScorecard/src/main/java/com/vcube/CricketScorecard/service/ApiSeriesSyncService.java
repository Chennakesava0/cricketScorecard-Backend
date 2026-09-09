package com.vcube.CricketScorecard.service;

import java.time.LocalDate;
import java.time.MonthDay;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.CricketScorecard.dto.SeriesResponseDTO;
import com.vcube.CricketScorecard.enums.SeriesFormat;
import com.vcube.CricketScorecard.enums.SeriesStatus;
import com.vcube.CricketScorecard.model.ApiSeries;
import com.vcube.CricketScorecard.repository.ApiSeriesRepository;

@Service
public class ApiSeriesSyncService {

    @Autowired
    private CricketApiService cricketApiService;

    @Autowired
    private ApiSeriesRepository apiSeriesRepository;


    public void syncSeries() {

        // Call Cricket API
        SeriesResponseDTO response =
                cricketApiService.getSeries();


        // No response
        if (response == null) {
            return;
        }


        // No series data
        if (response.getData() == null ||
            response.getData().isEmpty()) {

            return;
        }


        // Process every series
        response.getData().forEach(series -> {

        	String seriesId = series.getId();


        	if (seriesId == null ||
        		    seriesId.isBlank()) {
        		    return;
        		}


            // Find existing series
        	ApiSeries existingSeries =
        	        apiSeriesRepository
        	                .findBySeriesId(seriesId)
        	                .orElse(null);

        	int referenceYear = extractYearFromSeriesName(
        	        series.getName()
        	);

        	LocalDate startDate =
        	        parseDate(
        	                series.getStartDate(),
        	                referenceYear,
        	                null
        	        );

        	LocalDate endDate =
        	        parseDate(
        	                series.getEndDate(),
        	                referenceYear,
        	                startDate
        	        );
        	
        

            SeriesFormat seriesFormat =
                    determineSeriesFormat(
                            series.getOdiMatches(),
                            series.getT20Matches(),
                            series.getTestMatches()
                    );


            SeriesStatus status =
                    determineSeriesStatus(
                            startDate,
                            endDate
                    );


            if (existingSeries == null) {

                ApiSeries newSeries =
                        new ApiSeries();


                newSeries.setSeriesId(seriesId);


                newSeries.setSeriesName(series.getName());


                newSeries.setSeriesFormat(seriesFormat);


                newSeries.setSeason(
                        startDate != null
                                ? String.valueOf(
                                        startDate.getYear()
                                )
                                : null
                );


                newSeries.setStartDate(startDate);


                newSeries.setEndDate(endDate);


                newSeries.setStatus(status);


                // Do NOT hard-code category here


                apiSeriesRepository.save(newSeries);
            }


            else {

                existingSeries.setSeriesName(series.getName());


                existingSeries.setSeriesFormat(seriesFormat);


                existingSeries.setSeason(
                        startDate != null
                                ? String.valueOf(
                                        startDate.getYear()
                                )
                                : null
                );


                existingSeries.setStartDate(startDate);


                existingSeries.setEndDate(endDate);


                existingSeries.setStatus(status);


                // Do NOT change category yet


                apiSeriesRepository.save(existingSeries);
            }

        });
    }
    
    private int extractYearFromSeriesName(String seriesName) {

        int currentYear = Year.now().getValue();

        if (seriesName == null || seriesName.isBlank()) {
            return currentYear;
        }

        Pattern pattern =
                Pattern.compile("(20\\d{2})");

        Matcher matcher =
                pattern.matcher(seriesName);

        if (matcher.find()) {

            return Integer.parseInt(
                    matcher.group(1)
            );
        }

        return currentYear;
    }


    private LocalDate parseDate(
            String date,
            int referenceYear,
            LocalDate startDate) {

        if (date == null || date.isBlank()) {
            return null;
        }

        date = date.trim();

        // =====================================================
        // Format 1:
        // 2027-03-18
        // =====================================================

        try {

            return LocalDate.parse(date);

        } catch (DateTimeParseException ignored) {
        }


        // =====================================================
        // Format 2:
        // Apr 11
        // Mar 06
        // Oct 18
        // Jan 08
        // =====================================================

        try {

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern(
                            "MMM d",
                            Locale.ENGLISH
                    );

            MonthDay monthDay =
                    MonthDay.parse(
                            date,
                            formatter
                    );

            int year = referenceYear;

            // If start date exists, use its year
            if (startDate != null) {
                year = startDate.getYear();
            }

            LocalDate parsed =
                    monthDay.atYear(year);

            // -------------------------------------------------
            // Cross-year series
            //
            // Example:
            //
            // Start = Dec 17, 2026
            // End   = Jan 15
            //
            // First Jan 15 becomes Jan 15, 2026
            // which is before Dec 17, 2026.
            //
            // Therefore change it to Jan 15, 2027.
            // -------------------------------------------------

            if (startDate != null &&
                parsed.isBefore(startDate)) {

                parsed = parsed.plusYears(1);
            }

            return parsed;

        } catch (DateTimeParseException ignored) {
        }


        // =====================================================
        // Format 3:
        // Apr 11, 2027
        // =====================================================

        try {

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern(
                            "MMM d, yyyy",
                            Locale.ENGLISH
                    );

            return LocalDate.parse(
                    date,
                    formatter
            );

        } catch (DateTimeParseException ignored) {
        }


        // =====================================================
        // Format 4:
        // 11 Apr 2027
        // =====================================================

        try {

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern(
                            "d MMM yyyy",
                            Locale.ENGLISH
                    );

            return LocalDate.parse(
                    date,
                    formatter
            );

        } catch (DateTimeParseException ignored) {
        }


        // =====================================================
        // Format 5:
        // 11-Apr-2027
        // =====================================================

        try {

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern(
                            "d-MMM-yyyy",
                            Locale.ENGLISH
                    );

            return LocalDate.parse(
                    date,
                    formatter
            );

        } catch (DateTimeParseException ignored) {
        }


        // =====================================================
        // Nothing matched
        // =====================================================

        System.out.println(
                "Unable to parse series date: " + date
        );

        return null;
    }

    private SeriesFormat determineSeriesFormat(
            Integer odi,
            Integer t20,
            Integer test) {

        boolean hasOdi =
                odi != null && odi > 0;

        boolean hasT20 =
                t20 != null && t20 > 0;

        boolean hasTest =
                test != null && test > 0;


        int formatCount = 0;


        if (hasOdi) {
            formatCount++;
        }


        if (hasT20) {
            formatCount++;
        }


        if (hasTest) {
            formatCount++;
        }


        if (formatCount > 1) {
            return SeriesFormat.MULTI_FORMAT;
        }


        if (hasOdi) {
            return SeriesFormat.ODI;
        }


        if (hasT20) {
            return SeriesFormat.T20;
        }


        if (hasTest) {
            return SeriesFormat.TEST;
        }


        return null;
    }


    private SeriesStatus determineSeriesStatus(
            LocalDate startDate,
            LocalDate endDate) {

        LocalDate today = LocalDate.now();

        // Both dates available
        if (startDate != null && endDate != null) {

            if (today.isBefore(startDate)) {
                return SeriesStatus.UPCOMING;
            }

            if (today.isAfter(endDate)) {
                return SeriesStatus.COMPLETED;
            }

            return SeriesStatus.LIVE;
        }

        // Only start date available
        if (startDate != null) {

            if (today.isBefore(startDate)) {
                return SeriesStatus.UPCOMING;
            }

            // Series has started but end date is unknown
            return SeriesStatus.LIVE;
        }

        // Only end date available
        if (endDate != null) {

            if (today.isAfter(endDate)) {
                return SeriesStatus.COMPLETED;
            }

            return SeriesStatus.LIVE;
        }

        // No dates available
        return SeriesStatus.UPCOMING;
    }
}