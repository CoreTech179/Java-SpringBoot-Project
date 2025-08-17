package com.firstProject.journalApplication.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Getter
@Setter
public class WeatherResponse {

    private Current current;

    @Getter
    @Setter
    public class Current{

        private int temperature;

        @JsonProperty("weather_descriptions")
        private List<String> weatherDescriptions;

//        Basically @JsonProperty annotation tells that we have written this particular filed in a Camel Case convension but the actual spelling is written like this (i.e. weather_descriptions)

        @JsonProperty("wind_speed")
        private int windSpeed;

        private int humidity;

        @JsonProperty("feelslike")
        private int feelsLike;

    }

}
