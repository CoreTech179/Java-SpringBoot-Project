package com.firstProject.journalApplication.services;

import com.firstProject.journalApplication.entity.JournalEntry;
import com.firstProject.journalApplication.entity.User;
import com.firstProject.journalApplication.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

//@Component
//  Here we can remove @Component annotation & write @Service Annotation because both the annotation will create a Bean of this class.

//  Q. What is the use of this @Service annotation ?
//  --> Basically it is recommended by the Spring boot to apply @Service annotation before a class where our actual business logic is written down. We can also write @Component annotation there is no issue, but it is recommended.
@Service
public class JournalEntryServices{

    @Autowired
    private JournalEntryRepository journalEntryRepositoryReference;

    @Autowired
    private UserServices userServicesReference;

    @Transactional
    public void saveEntry(JournalEntry journalEntryReference, String userName){
        Optional<User> userReferenceIsPresent = userServicesReference.findByUsername(userName);
        if(userReferenceIsPresent.isPresent()){
            JournalEntry savedEntryReference = journalEntryRepositoryReference.save(journalEntryReference);
            userReferenceIsPresent.get().getUserJournalEntriesReferences().add(savedEntryReference);
//            Right now it is saved in memory only because although we have saved the entry it is temporary, therefore we need to store inside the db permanently with the updated User.
            userServicesReference.saveEntry(userReferenceIsPresent.get());
        }
    }

//    Basically the above method is having a flaw (i.e. suppose it has successfully saved a Journal Entry inside the "journal_entries" table & then on the next line some error occurred & the reference of that particular Journal which is associated with a particular user is not saved). Therefore, we have to make these operation as Transaction operation (That means if any error occurred then no changes will be saved inside the db). All the Operations will be rolled back if anything is saved.

//    In simple terms --> if successful then all the operation should be successful together. If eny error occurred then all the operations will be declared as failed. But no partial successful operation.

    public void saveEntry(JournalEntry journalEntryReference){
        journalEntryRepositoryReference.save(journalEntryReference);
    }

    public List<JournalEntry> findAllJournals(){
        return journalEntryRepositoryReference.findAll();
    }

    public Optional<JournalEntry> findJournalById(ObjectId id){
        return journalEntryRepositoryReference.findById(id);
//        Basically here it finds whether the ID of an Object present inside the dataBase is matching or not, if matching then it will return the corresponding reference or Pointer of that specific Object or Else it will return null if there is a no match for the given ObjectId inside the db.
    }

//    Q. What is Optional?
//    --> Basically it is a Generic Type of Box that may contain a value or not. If value is present then true or else Null

    public void deleteJournalById(ObjectId id, String userName){
        Optional<User> userIsExist = userServicesReference.findByUsername(userName);
        if(userIsExist.isPresent()){
            boolean IsRemoved = userIsExist.get().getUserJournalEntriesReferences().removeIf(x -> x.getId().equals(id));// So this means it will 1st access the List of Journal Entry references that is stored inside the user table & then it will go to that particular Object & if that id inside that Object is equals to the id that we have provided matches then we simply remove this reference from the List.
//            Now it is removed temporary, now we need to save the updated user
            if(IsRemoved){
                userServicesReference.saveEntry(userIsExist.get());
                journalEntryRepositoryReference.deleteById(id);
            }
        }
//        Since we are just deleting the Journal therefore there is no question of returning a reference of that Object. Just simply delete that specific Object.
    }

    public JournalEntry updateJournalById(ObjectId id, JournalEntry newJournalReference){
        JournalEntry oldJournalReferenceIsExist = journalEntryRepositoryReference.findById(id).orElse(null);
        if(oldJournalReferenceIsExist != null){
            oldJournalReferenceIsExist.setDate(LocalDateTime.now());
            oldJournalReferenceIsExist.setTitle(newJournalReference.getTitle() != null && !newJournalReference.getTitle().isEmpty() ? newJournalReference.getTitle() : oldJournalReferenceIsExist.getTitle());
            oldJournalReferenceIsExist.setContent(newJournalReference.getContent() != null && !newJournalReference.getContent().isEmpty() ? newJournalReference.getContent() : oldJournalReferenceIsExist.getContent());
//        After making changes to the Title or content or both then Save the updated content to the db permanently.
            journalEntryRepositoryReference.save(oldJournalReferenceIsExist);
            return newJournalReference;
        }
        return oldJournalReferenceIsExist;
    }

}
