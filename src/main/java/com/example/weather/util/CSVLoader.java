package com.example.weather.util;

import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Component;

import com.example.weather.model.Weather;
import com.example.weather.repository.WeatherRepository;
import com.opencsv.CSVReader;

import jakarta.annotation.PostConstruct;

@Component
public class CSVLoader {

    private final WeatherRepository repository;

    public CSVLoader(WeatherRepository repository) {
        this.repository = repository;
    }
    @PostConstruct
    public void loadCSV() throws Exception {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HH:mm");

        try (CSVReader reader = new CSVReader(
                new InputStreamReader(
                        getClass().getResourceAsStream("/testset.csv")
                )
        )) {

            String[] line;
            reader.readNext(); // skip header

            while ((line = reader.readNext()) != null) {

            	LocalDateTime dateTime = LocalDateTime.parse(line[0], formatter);

            	Weather weather = new Weather();
            	weather.setDate(dateTime.toLocalDate());

            	// Correct column mapping
            	weather.setCondition(line[1]);                       // _conds
            	weather.setHumidity(parseDoubleSafe(line[6]));      // _hum
            	weather.setPressure(parseDoubleSafe(line[8]));      // _pressurem
            	weather.setTemperature(parseDoubleSafe(line[11]));  // _tempm
            	weather.setHeatIndex(parseDoubleSafe(line[5]));     // _heatindexm

            	repository.save(weather);
            }
        }
    }
    private Double parseDoubleSafe(String value) {
        try {
            return Double.parseDouble(value);
        } catch (Exception e) {
            return 0.0;
        }
    }    
}
