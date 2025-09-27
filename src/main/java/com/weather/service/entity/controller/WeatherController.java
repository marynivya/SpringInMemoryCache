package com.weather.service.entity.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.weather.service.entity.Weather;
import com.weather.service.entity.repository.WeatherRepository;
import com.weather.service.entity.service.WeatherService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class WeatherController {
	
	private final WeatherRepository weatherRepository;
	private final WeatherService weatherService;
	
	@GetMapping("/all")
	public List<Weather> getAllWeather(){
		return weatherRepository.findAll();
	}
	@GetMapping
	public String getWeather(@RequestParam String city){
		
		String weatherByCity= weatherService.getWeatherByCity(city);
		return weatherByCity;
	}
	
	@PostMapping
	public Weather addWeather(@RequestBody Weather weather) {
		return weatherRepository.save(weather);
	}
	@PutMapping("/{city}")
	public String updateWeather(@RequestParam String weatherUpdate, @PathVariable String city) {
		return weatherService.updateWeather(weatherUpdate,city);
	}
	@DeleteMapping("/{city}")
	 public String deleteWeather(@PathVariable String city) {
	        weatherService.deleteWeather(city);
	        return "Weather data for " + city + " has been deleted and cache evicted.";
	    }

}
