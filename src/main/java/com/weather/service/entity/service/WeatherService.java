package com.weather.service.entity.service;

import java.util.Optional;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.weather.service.entity.Weather;
import com.weather.service.entity.repository.WeatherRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WeatherService {
	
	private final WeatherRepository weatherRepository;
	
	@Cacheable(value = "weather", key ="#city")
	public String getWeatherByCity(String city) {
        System.out.println("Fetching data from DB for city: " + city);
        Optional<Weather> weather = weatherRepository.findByCity(city);
        return weather.map(Weather::getForecast).orElse("Weather data not available");
    }

	 @CachePut(value="weather", key="#city")
	public String updateWeather(String weatherUpdate, String city) {
		  weatherRepository.findByCity(city).ifPresent(weather -> {
	            weather.setForecast(weatherUpdate);
	            weatherRepository.save(weather);
	        });
	        return weatherUpdate;
	}
	@CacheEvict(value = "weather",key = "#city")
	public void deleteWeather(String city) {
        System.out.println("Removing weather data for city: " + city);
        weatherRepository.deleteByCity(city);
    }

}
