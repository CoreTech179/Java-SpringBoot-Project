package com.firstProject.journalApplication.controller;

import com.firstProject.journalApplication.entity.User;
import com.firstProject.journalApplication.services.LoadUserByUsernameFromDbImplementation;
import com.firstProject.journalApplication.services.UserServices;
import com.firstProject.journalApplication.utilJWT.JwtUtil;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/public")
@Slf4j
@Tag(name="Public API's")
public class PublicController {

    @Autowired
    private UserServices userServicesReference;

    @Autowired
    private AuthenticationManager authenticationManagerReference;

    @Autowired
    private LoadUserByUsernameFromDbImplementation loadUserByUsernameFromDbImplementationReference;

    @Autowired
    private JwtUtil jwtUtilReference;


    @GetMapping
    public ResponseEntity<?> checkServer(){
        try{
//            return "Server Started Successfully!";
            return new ResponseEntity<>("Server Started Successfully",HttpStatus.OK);

        }catch (Exception e){
            log.error("Server not started! ", e);
        }
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    //   Here creating a user must be public because anyone can come & create a username & password but other endpoints such as update, delete must be authenticated.
    //    Therefore, we will copy & paste this createUser function inside the Public Controller by changing the name of the PublicController controller
    @PostMapping("/signup")
    public ResponseEntity<?> signUp(@RequestBody User newUserReference){
//        Object of User class will be automatically created by the Spring Boot. This "newUserReference" variable will only store the reference of the created User Object.
        Optional<User> userReferenceIsExist = userServicesReference.findByUsername(newUserReference.getUsername());
//        The above statement will check inside the db that whether that particular user that we are trying to create is already present inside the db or not.
//        If present then there is no way to create the same user.

        if(userReferenceIsExist.isPresent()){
            return new ResponseEntity<>("User already Exist! User not created!", HttpStatus.OK);
        }
        userServicesReference.saveEntryByEncryptingPassword(newUserReference);
        return new ResponseEntity<>(newUserReference, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User newUserReference){
        try{
            authenticationManagerReference.authenticate(new UsernamePasswordAuthenticationToken(newUserReference.getUsername(), newUserReference.getPassword())); // authenticate whether the username & password are correct or not.
            UserDetails idCard = loadUserByUsernameFromDbImplementationReference.loadUserByUsername(newUserReference.getUsername());
//            then it loads the entire user details of a user as an id card (i.e. It is having your name, roles, authorities(what can you do),....,etc)
            String jwtToken = jwtUtilReference.generateJwtToken(idCard.getUsername()); // This will create a JWT token for that particular user only
            return new ResponseEntity<>(jwtToken, HttpStatus.OK);
        }catch (Exception e){
            log.error("Error occurred while login!", e);
            return new ResponseEntity<>("Incorrect username or password !", HttpStatus.BAD_REQUEST);
        }
    }
}
