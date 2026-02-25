package com.example.weather.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.weather.dto.TemperatureStatsDTO;
import com.example.weather.model.Weather;
import com.example.weather.repository.WeatherRepository;

@Service
public class WeatherServiceImpl implements WeatherService {

    private final WeatherRepository repository;

    public WeatherServiceImpl(WeatherRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Weather> getByDate(LocalDate date) {
        return repository.findByDate(date);
    }

    @Override
    public List<Weather> getByMonth(int month) {
        return repository.findByMonth(month);
    }
    @Override
    public List<Weather> filterWeather(Double minTemp, Double maxTemp, String sortBy) {

        return repository.filterWeather(
                minTemp,
                maxTemp,
                org.springframework.data.domain.Sort.by(
                        org.springframework.data.domain.Sort.Direction.ASC,
                        sortBy
                )
        );
    }

    @Override
    public TemperatureStatsDTO getMonthlyStats(int year, int month) {

        Object[] result = repository.getMonthlyTemperatureStats(year, month);

        return new TemperatureStatsDTO(
                (Double) result[0],  
                (Double) result[1], 
                (Double) result[2]   
        );
    }
}