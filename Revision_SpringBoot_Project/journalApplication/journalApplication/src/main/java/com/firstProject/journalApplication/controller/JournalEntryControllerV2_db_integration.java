package com.firstProject.journalApplication.controller;

/*
 Q. What are Controllers ?

 --> Basically these are some special type of Classes that handles our HTTP requests.

*/

import com.firstProject.journalApplication.entity.JournalEntry;
import com.firstProject.journalApplication.entity.User;
import com.firstProject.journalApplication.services.JournalEntryServices;
import com.firstProject.journalApplication.services.UserServices;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/journal")
@Tag(name = "Journal API's")
// With the help of this @Tag annotation we can name our APIs & by description we can write a description about the URL
public class JournalEntryControllerV2_db_integration {

    @Autowired
    private JournalEntryServices journalEntryServicesReference;

    @Autowired
    private UserServices userServicesReference;

//    Basically this List will store the references of each JournalEntry Object which is created by the user.
//    Since we know Spring Security therefore we will not provide "userName" on the path variable from now onwards. Because When we hit an endpoint with correct username & password
//    then it is stored inside the security context holder.
    @GetMapping("/getAllEntries")
    public ResponseEntity<?> getAllJournalEntriesOfParticularUser(){
//        Now we will change the name of this function because we want that this function will only fetch those entries only which is associated with a particular userName.
//        ResponseEntity<?> means we can return anything.
        String userName = SecurityContextHolder.getContext().getAuthentication().getName(); // The control will reach here only if we have entered correct username & password.
        Optional<User> userReferenceIsPresent = userServicesReference.findByUsername(userName);
//        List<JournalEntry> listOfJournalReferences =  journalEntryServicesReference.findAllJournals();
        if(userReferenceIsPresent.isPresent()){
            List<JournalEntry> userJournalEntriesReferences = userReferenceIsPresent.get().getUserJournalEntriesReferences();
            if(userJournalEntriesReferences != null && !userJournalEntriesReferences.isEmpty()){
               return new ResponseEntity<>(userJournalEntriesReferences, HttpStatus.OK);
           }
        }
       return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

//    Basically @RequestBody is like telling the Spring Boot that Hey please take the data from the request & convert it into Java object such that I can use it on my code.
    @PostMapping("/create")
    public ResponseEntity<String> createJournalEntry(@RequestBody JournalEntry journalEntryRef){
//        Now we will customise our all ends points status codes
//        Now will save the Journal Entry by user.
        String userName = SecurityContextHolder.getContext().getAuthentication().getName(); // The control will get here only if we have entered correct userName & password
        try{
            journalEntryRef.setDate(LocalDateTime.now());
            journalEntryServicesReference.saveEntry(journalEntryRef, userName);
//        return "New Journal Added Successfully!";
            return new ResponseEntity<>("New Journal Added Successfully", HttpStatus.CREATED);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//            Bad_request means if there is some error occurred while hitting the "/create" endpoint then it will throw 201 status code as a Bad request.
        }
    }

//    Basically here we are getting a particular journal by its id.
//    Since we want to find a journal by its "ID" therefore we have to give the journal id on the URL & then with the help of @PathVariable it extracts that specific id & pass down to the function parameter & print that corresponding journal.
    @GetMapping("/id/{myId}")
    public ResponseEntity<JournalEntry> getJournalById(@PathVariable ObjectId myId){
//        return journalEntryServicesReference.findJournalById(myId).orElse(null);
//      Now we will use ResponseEntity class to customize the status code. If ObjectId is not found then it will return status code  as Not found! or Else it will return 200 as OK

        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User> userIsExist = userServicesReference.findByUsername(userName);

        if(userIsExist.isPresent()){
            List<JournalEntry> getReference = userIsExist.get().getUserJournalEntriesReferences().stream().filter(entry -> entry.getId().equals(myId)).collect(Collectors.toList());

            if(!getReference.isEmpty()){
                Optional<JournalEntry> journalReference = journalEntryServicesReference.findJournalById(myId);
                if(journalReference.isPresent()){
                    return new ResponseEntity<>(journalReference.get(), HttpStatus.OK);
        //            Since Optional is a box & it may contain a value or not. Therefore, to retrieve that value from the box we use get() method.
                }
            }
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/id/{myId}")
    public ResponseEntity<?> deleteJournalById(@PathVariable ObjectId myId){
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User> userIsExist = userServicesReference.findByUsername(userName);

        if(userIsExist.isPresent()){
            List<JournalEntry> getReference = userIsExist.get().getUserJournalEntriesReferences().stream().filter(entry -> entry.getId().equals(myId)).collect(Collectors.toList());

            if(!getReference.isEmpty()){
                journalEntryServicesReference.deleteJournalById(myId, userName);
            //     return "Journal Deleted Successfully!";
                return new ResponseEntity<>("Journal Entry Deleted Successfully!", HttpStatus.OK);
            }
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/id/{myId}")
    public ResponseEntity<JournalEntry> updateJournalById(@PathVariable ObjectId myId, @RequestBody JournalEntry newReference){
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User> userIsExist = userServicesReference.findByUsername(userName);
        if(userIsExist.isPresent()){
            List<JournalEntry> getReference = userIsExist.get().getUserJournalEntriesReferences().stream().filter(entryRef -> entryRef.getId().equals(myId)).collect(Collectors.toList());

            if(!getReference.isEmpty()){
                journalEntryServicesReference.updateJournalById(myId, newReference);
        //      return  newReference;
                return new ResponseEntity<>(newReference, HttpStatus.OK);

            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_MODIFIED);
    }

}
