package com.example.weather.dto;

public class TemperatureStatsDTO {

    private Double maxTemperature;
    private Double minTemperature;
    private Double averageTemperature;

    public TemperatureStatsDTO() {
    }

    public TemperatureStatsDTO(Double maxTemperature,
                               Double minTemperature,
                               Double averageTemperature) {
        this.maxTemperature = maxTemperature;
        this.minTemperature = minTemperature;
        this.averageTemperature = averageTemperature;
    }

    public Double getMaxTemperature() {
        return maxTemperature;
    }

    public void setMaxTemperature(Double maxTemperature) {
        this.maxTemperature = maxTemperature;
    }

    public Double getMinTemperature() {
        return minTemperature;
    }

    public void setMinTemperature(Double minTemperature) {
        this.minTemperature = minTemperature;
    }

    public Double getAverageTemperature() {
        return averageTemperature;
    }

    public void setAverageTemperature(Double averageTemperature) {
        this.averageTemperature = averageTemperature;
    }
}