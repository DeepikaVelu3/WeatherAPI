package com.example.weather.service;

import java.time.LocalDate;
import java.util.List;

import com.example.weather.dto.TemperatureStatsDTO;
import com.example.weather.model.Weather;

public interface WeatherService {

    List<Weather> getByDate(LocalDate date);

    List<Weather> getByMonth(int month);   // ✅ ADD THIS

    TemperatureStatsDTO getMonthlyStats(int year, int month);

    List<Weather> filterWeather(Double minTemp, Double maxTemp, String sortBy);
}