package com.example.weather.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.weather.dto.TemperatureStatsDTO;
import com.example.weather.model.Weather;
import com.example.weather.service.WeatherService;
@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService service;

    public WeatherController(WeatherService service) {
        this.service = service;
    }

    @GetMapping("/date")
    public List<Weather> getByDate(@RequestParam String date) {
        return service.getByDate(LocalDate.parse(date));
    }

    @GetMapping("/month")
    public List<Weather> getByMonth(@RequestParam int month) {
        return service.getByMonth(month);
    }

    @GetMapping("/filter")
    public List<Weather> filter(
            @RequestParam(required = false) Double minTemp,
            @RequestParam(required = false) Double maxTemp,
            @RequestParam(defaultValue = "date") String sortBy) {

        return service.filterWeather(minTemp, maxTemp, sortBy);
    }

    @GetMapping("/stats")
    public TemperatureStatsDTO getMonthlyStats(
            @RequestParam int year,
            @RequestParam int month) {

        return service.getMonthlyStats(year, month);
    }
}