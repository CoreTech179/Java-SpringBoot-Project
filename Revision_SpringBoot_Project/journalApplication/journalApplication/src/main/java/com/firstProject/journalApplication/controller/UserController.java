package com.firstProject.journalApplication.controller;

import com.firstProject.journalApplication.entity.User;
import com.firstProject.journalApplication.repository.UserRepository;
import com.firstProject.journalApplication.response.WeatherResponse;
import com.firstProject.journalApplication.services.UserServices;
import com.firstProject.journalApplication.services.WeatherService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
@Tag(name = "User API's", description = "Find, Update, Delete, Weather-response")
public class UserController {

    @Autowired
    private UserServices userServicesReference;

    @Autowired
    private UserRepository userRepositoryReference;
    
    @Autowired
    private WeatherService weatherServiceReference;

//    @GetMapping
//    public List<User> getAllUsers(){
//        return userServicesReference.findAllUsers();
//    }

    @GetMapping
    public ResponseEntity<?> findUserByUsername(){
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User> referenceBox = userRepositoryReference.findByUsername(userName);
        if(referenceBox.isPresent()){
            return new ResponseEntity<>(referenceBox.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

//    Here we are sending userName on the Path parameter which is technically wrong. When a particular user enters correct username & password & hit a particular endpoint then the username & the password are stored inside the Security Context holder. So we will fetch the username & password from there whenever required.
//    @PutMapping("/{username}")
    @PutMapping
    public ResponseEntity<User> updateUser(@RequestBody User newUserReference){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User userReferenceIsExist = userServicesReference.findByUsername(username).orElse(null);
        if(userReferenceIsExist != null){
            userReferenceIsExist.setUsername(!newUserReference.getUsername().isEmpty() ? newUserReference.getUsername() : userReferenceIsExist.getUsername());
            userReferenceIsExist.setPassword(!newUserReference.getPassword().isEmpty() ? newUserReference.getPassword() : userReferenceIsExist.getPassword());
//            Since this statement (newUserReference.getPassword() != null) will be always true because we have applied @Nonnull annotation therefore we can remove this statement
//            Now permanently save it inside the db
//            userServicesReference.saveEntry(userReferenceIsExist);
            userServicesReference.saveEntryByEncryptingPassword(userReferenceIsExist);
            return new ResponseEntity<>(userReferenceIsExist, HttpStatus.OK);
        }
        return new ResponseEntity<>(userReferenceIsExist, HttpStatus.NOT_MODIFIED);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUser(){
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        userRepositoryReference.deleteByUsername(userName);
        return new ResponseEntity<>("User deleted Successfully!", HttpStatus.OK);
    }

    @GetMapping("/greetings/{city}")
    public ResponseEntity<?> greetings(@PathVariable String city){
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        WeatherResponse weatherResponse = weatherServiceReference.getWeather(city);
        String greet = "";
        if(weatherResponse != null){
            greet = ", Weather feels like "+ weatherResponse.getCurrent().getFeelsLike();
        }
        return new ResponseEntity<>("Hi "+userName +greet, HttpStatus.OK);
    }

}
