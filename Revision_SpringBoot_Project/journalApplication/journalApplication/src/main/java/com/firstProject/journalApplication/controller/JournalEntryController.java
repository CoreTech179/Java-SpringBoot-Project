package com.firstProject.journalApplication.controller;

/*
 Q. What are Controllers ?

 --> Basically these are some special type of Classes that handles our HTTP requests.

*/

import com.firstProject.journalApplication.entity.JournalEntry;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.bson.types.ObjectId;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/_journal")
@Tag(name="Basic Controller", description = "Ignore this controller")
public class JournalEntryController {

    /*
        here we are storing Objects of Journal Entry class everytime freshly because it is an in-memory storage.
     */
//    private final Map<Long, JournalEntry> mapOfEntries = new HashMap<>();
//    private final Map<String, JournalEntry> mapOfEntries = new HashMap<>();
    private final Map<ObjectId, JournalEntry> mapOfEntries = new HashMap<>();

//    Basically this List will store the references of each JournalEntry Object which is created by the user.
    @GetMapping("/getAllEntries")
    public List<JournalEntry> getAllJournalEntries(){
        return new ArrayList<>(mapOfEntries.values());
//        Since mapOfEntries storing the references of the objects therefore before sending the data to the Postman Spring do this task automatically. (i.e. Oh, I have to send a List<JournalEntry> back to the client (Postman). I need to convert it to JSON.)
        /*
            Steps:

            1. Spring uses Jackson & traverse each references present inside the list.

            2. It looks inside each JournalEntry object (via getters or fields).

            3. It builds a JSON object for each one.

            4. Finally, it sends the entire JSON list to Postman.
        */
    }

//    Basically @RequestBody is like telling the Spring Boot that Hey please take the data from the request & convert it into Java object such that I can use it on my code.
    @PostMapping("/create")
    public String createJournalEntry(@RequestBody JournalEntry journalEntryRef){

//        The meaning of this line (@RequestBody JournalEntry journalEntryRef) is: Hey, I received some JSON. I converted it into a JournalEntry object for you automatically using the new keyword in java & Here’s the reference to that particular object – use it as "journalEntryRef".

        mapOfEntries.put(journalEntryRef.getId(), journalEntryRef);
        return "A new Journal Added successfully !";
    }

//    Basically here we are getting a particular journal by its id.
//    Since we want to find a journal by its "ID" therefore we have to give the journal id on the URL & then with the help of @PathVariable it extracts that specific id & pass down to the function parameter & print that corresponding journal.
    @GetMapping("/id/{myId}")
    public JournalEntry getJournalById(@PathVariable ObjectId myId){
       return mapOfEntries.get(myId);
//       Basically Here we are just matching that "myId" is matching with which corresponding reference & after that the reference whichever is matching, it goes to that object & then the spring automatically sees inside the Object what is present through getters & return the response to the Client.
    }

    @DeleteMapping("/id/{myId}")
    public String deleteJournalById(@PathVariable ObjectId myId){
        mapOfEntries.remove(myId);
        return "Entry removed Successfully!";
//        Basically here we are removing the corresponding reference from the Map that matches with the ID number. Because the Map is storing only the references of each Journal Object.
    }

    @PutMapping("/id/{myId}")
    public String updateJournalById(@PathVariable ObjectId myId, @RequestBody JournalEntry newReference){
        mapOfEntries.put(myId, newReference);
        return "Journal Updated Successfully";
    }

}
