package com.firstProject.journalApplication.services;

import com.firstProject.journalApplication.entity.User;
import com.firstProject.journalApplication.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Optional;

//@Component
@Service
public class LoadUserByUsernameFromDbImplementation implements UserDetailsService {

    @Autowired
    private UserRepository userRepositoryReference;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> userIsExist = userRepositoryReference.findByUsername(username);
        if(userIsExist.isPresent()){
            UserDetails buildTemporaryIdCard = org.springframework.security.core.userdetails.User.builder()
                    .username(userIsExist.get().getUsername())
                    .password(userIsExist.get().getPassword())
                    .roles(userIsExist.get().getRoles().toArray(new String[0])) // new String[0] is just for the Array Type. Since roles expects an Array but our is a List, therefore to convert it from List to Array we do like this
                    .build();
            return buildTemporaryIdCard;
//            So basically here when a user hit an authenticated endpoint for the 1st time & give its "userName" & "passWord" then loadUserByUsername() method will go inside the Db & builds a temporary ID card (i.e. UserDetails object) containing "userName, passWord, Roles, etc."
//            Then the Spring Security compares the Name on the ID card with the name you have given & also the hashed password. If both matches then access is granted & officially authenticated for the rest of the session until you log out.
        }
        throw new UsernameNotFoundException("Username not found" +username);
    }
}
