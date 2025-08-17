package com.firstProject.journalApplication.services;

import com.firstProject.journalApplication.entity.User;
import com.firstProject.journalApplication.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;


@Component
@Slf4j
@Service
public class UserServices {

    @Autowired
    private UserRepository userRepositoryReference;

    private static final PasswordEncoder passwordEncoderReference = new BCryptPasswordEncoder();

    public void saveEntry(User userReference){
        try{
            userReference.setRoles(Arrays.asList("USER"));
            userRepositoryReference.save(userReference);

        }catch (Exception e){
            log.error("Unable to save the user! ", e);
//            We are wondering that if we can print the exception by "System.out.println" method then why we need logging.
//            We need logging because by printing the error with "System.out.println" method will not clarify properly where's the issue is it will print a plain error. But with logging we can throw our custom errors & get to know properly where the issue is.
        }
    }

    public void saveEntryByEncryptingPassword(User userReference){
        try{
            userReference.setPassword(passwordEncoderReference.encode(userReference.getPassword()));
            userReference.setRoles(Arrays.asList("USER"));
            userRepositoryReference.save(userReference);
        }catch (Exception e){
            log.error("Unable to save by encrypting the password!", e);
        }
    }

    public void saveAdmin(User userReference){
        try{
            userReference.setPassword(passwordEncoderReference.encode(userReference.getPassword()));
            userReference.setRoles(Arrays.asList("USER", "ADMIN"));
            userRepositoryReference.save(userReference);

        }catch (Exception e){
            log.error("Unable to save the Admin! ", e);
        }
    }

    public List<User> findAllUsers(){
        List<User> userReferences = new ArrayList<>();
        try {
            userReferences = userRepositoryReference.findAll();

        }catch (Exception e){
            log.error("Unable to retrieve the User references from the database! ", e);
        }
        return userReferences;
    }

    public Optional<User> findUserById(ObjectId id){
        return userRepositoryReference.findById(id);
//        Basically here it finds whether the ID of an Object present inside the dataBase is matching or not, if matching then it will return the corresponding reference or Pointer of that specific Object or Else it will return null if there is a no match for the given ObjectId inside the db.
    }

//    Q. What is Optional?
//    --> Basically it is a Generic Type of Box that may contain a value or not. If value is present then true or else Null

    public void deleteUserById(ObjectId id){
        userRepositoryReference.deleteById(id);
//        Since we are just deleting the Journal therefore there is no question of returning a reference of that Object. Just simply delete that specific Object.
    }

    public Optional<User> findByUsername(String username){
        Optional<User> userRefExist = userRepositoryReference.findByUsername(username);
         return userRefExist;
//        This method will return the reference of a particular User Object.
    }

}
