package com.example.demka.weather.controller;

import com.example.demka.weather.WeatherCache;
import com.example.demka.weather.model.*;
import com.example.demka.weather.model.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherCache cache;
    private final RestTemplate restTemplate;

    @Value("${weather.appid}")
    private String appId;

    @Value("${weather.url}")
    private String weatherUrl;

    public WeatherController(WeatherCache cache, RestTemplate restTemplate) {
        this.cache = cache;
        this.restTemplate = restTemplate;
    }

    @GetMapping
    public Root getWeather(
            @RequestParam String lat,
            @RequestParam String lon
    ) {
        String key = lat + ":" + lon;

        Root cached = cache.get(key);
        if (cached != null) {
            return cached;
        }

        try {
            String request = String.format(
                    "%s?lat=%s&lon=%s&units=metric&appid=%s",
                    weatherUrl, lat, lon, appId
            );

            Root response = restTemplate.getForObject(request, Root.class);
            cache.put(key, response);
            return response;

        } catch (Exception e) {
            Root mock = createMockWeather(lat, lon);
            cache.put(key, mock);
            return mock;
        }
    }

    private Root createMockWeather(String lat, String lon) {

        Coord coord = new Coord(Double.parseDouble(lon), Double.parseDouble(lat));

        Main main = new Main(
                20.0, 19.2, 18.5, 21.0,
                1012, 60, 1012, 998
        );

        ArrayList<Weather> weatherList = new ArrayList<>();
        weatherList.add(new Weather(800, "Clear", "clear sky", "01d"));

        return new Root(
                coord,
                weatherList,
                "stations",
                main,
                10000,
                new Wind(4.0, 100, 6.0),
                new Clouds(5),
                (int) (System.currentTimeMillis() / 1000),
                new Sys("RU", 0, 0),
                10800,
                0,
                "MockCity",
                200
        );
    }
}