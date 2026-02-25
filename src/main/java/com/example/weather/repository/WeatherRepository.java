package com.example.weather.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.weather.model.Weather;

@Repository
public interface WeatherRepository extends JpaRepository<Weather, Long> {

    List<Weather> findByDate(LocalDate date);

    @Query("SELECT w FROM Weather w WHERE MONTH(w.date) = :month")
    List<Weather> findByMonth(@Param("month") int month);

    @Query("SELECT MAX(w.temperature), MIN(w.temperature), " +
           "AVG(w.temperature) FROM Weather w " +
           "WHERE YEAR(w.date) = :year AND MONTH(w.date) = :month")
    Object[] getMonthlyTemperatureStats(@Param("year") int year,
                                        @Param("month") int month);

    // ✅ ADD THIS METHOD
    @Query("SELECT w FROM Weather w WHERE " +
           "(:minTemp IS NULL OR w.temperature >= :minTemp) AND " +
           "(:maxTemp IS NULL OR w.temperature <= :maxTemp)")
    List<Weather> filterWeather(
            @Param("minTemp") Double minTemp,
            @Param("maxTemp") Double maxTemp,
            Sort sort
    );
}