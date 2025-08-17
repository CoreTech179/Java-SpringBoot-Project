package com.firstProject.journalApplication.services;

import com.firstProject.journalApplication.cache.AppCache;
import com.firstProject.journalApplication.response.WeatherResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Component
@Service
public class WeatherService {

//    private static final String apiKey = "b724587cea7c180932ab609b6a2c3c26";
//    Here we have hard-coded the api key which is not correct for sure.
//    Therefore, we will declare this api key on the "application.yml" file & use that value with the help of @Value("@{variable_Name}") annotation

//    @Value("${weather-api-key}") // We can also write like this
    @Value("${weather.api.key}")
    private String apiKey;

//    private static final String URL = "http://api.weatherstack.com/current?access_key=<API_KEY>&query=<CITY>";

//    Now we will store this URL inside the db because we will not change this URL frequently.

//    Q. Why we are storing this URL inside the db?
//    --> We are storing this URL inside the db because here the URL is hardcoded which is not correct. Yes we can also save this URL inside the YML file.

//    Now we will not use this hardcoded URL. Now we will use appCache to load that URL from the in-memory cache.

    @Autowired
    private AppCache appCacheReference;

    /*
    *  Q. How we will hit this external API with the help of our code?
    *  --> In SpringBoot we have a class called "ResTemplate" and with the help of that class we can hit an external API with the help of our code.
    * */

    @Autowired
    private RestTemplate restTemplateReference;

//    We have injected the reference of RestTemplate class (i.e. We are telling the Spring boot to create an Object of RestTemplate class & store its reference inside that restTemplateReference variable).
//    but we haven't declared an implementation for it. Therefore, we have to declare its implementation on the Main class because for some in-built classes spring doesn't do it by itself.

    /*
    *  Now since we can hit the endpoint with the help of rest-Template class Reference then we need to represent the output into our Java class. Just Like for every endpoint we have a class for it.
    *
    * Example. To represent a user we have a User class with some pre-defined properties that a user must have.
    *
    * Therefore, we need to copy the JSON response & convert it into Java class using an online converter tool name (JSON TO POJO) & paste that class into our code. Such that we can represent it.
    *
    * Delete those fields from the class that you doesn't need. Keep those fields only that are useful to you, or you want to use.
    * */

    public WeatherResponse getWeather(String city){
//        String finalUrl = URL.replace("<CITY>", city).replace("<API_KEY>", apiKey);
        String finalUrl = appCacheReference.cacheMap.get("weather-api").replace("<CITY>", city).replace("<API_KEY>", apiKey);
        ResponseEntity<WeatherResponse> responseOfTypeWeatherResponseClass = restTemplateReference.exchange(finalUrl, HttpMethod.GET, null, WeatherResponse.class);
        WeatherResponse classReferenceOfTypeWeatherResponse = responseOfTypeWeatherResponseClass.getBody();
        return classReferenceOfTypeWeatherResponse;

//        Basically exchange method takes 4 parameters (i.e. 1st = from which URL we will get the Response, 2nd = Type of HTTP Verb, 3rd = Any type of Header(In our case no header), 4th = Class, where the JSON gets converted into our Java class for its representation)
    }

}
