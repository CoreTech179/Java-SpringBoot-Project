package com.firstProject.journalApplication.controller;


import com.firstProject.journalApplication.cache.AppCache;
import com.firstProject.journalApplication.entity.User;
import com.firstProject.journalApplication.services.UserServices;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/admin")
@Slf4j
@Tag(name="Admin API's", description = "Used By Admins Only")
public class AdminController {

    @Autowired
    private UserServices userServicesReference;

    @Autowired
    private AppCache appCacheReference;

    @GetMapping("/getAllUsers")
    public ResponseEntity<?> getAllUsers(){
        List<User> allUserReferences = userServicesReference.findAllUsers();
        if(allUserReferences != null && !allUserReferences.isEmpty()){
            return new ResponseEntity<>(allUserReferences, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping("/create-admin")
    public ResponseEntity<?> createNewAdmin(@RequestBody User userReference){

        Optional<User> userReferenceHavingRoleAdminIsExist = userServicesReference.findByUsername(userReference.getUsername());

        if(userReferenceHavingRoleAdminIsExist.isPresent()){
            return new ResponseEntity<>("Same name User having Role as Admin already Exist! Admin Not Created! ",HttpStatus.NO_CONTENT);
        }
        userServicesReference.saveAdmin(userReference);
        return new ResponseEntity<>(userReference, HttpStatus.CREATED);

    }

    @GetMapping("/clear-cache")
    public ResponseEntity<?> clearCacheAndLoadAllDataFresh(){
        appCacheReference.cacheInitialization();
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
