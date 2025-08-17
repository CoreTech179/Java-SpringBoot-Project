package com.firstProject.journalApplication.repository;

import com.firstProject.journalApplication.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DbAccessByUsingQueryAndCriteria {

    /*
        --> Till now, we extend MongoRepository to access any data from the database. But, why there is need of Criteria? What's the issue?

        --> 1st Problem is that we need to know the syntax of writing a method name in such a manner that the Spring boot will automatically generate the query for mongodb.

        --> 2nd Problem is that if we want to sort some value based on some conditions then it is difficult to implement because it is a quite complex query.

        --> Therefore we use the reference of Query class & use criteria to add some rules on our db query.

     */

    @Autowired
    private MongoTemplate mongoTemplateReference;

    public List<User> getAllUsersWhoOptForMoodAnalysis(){
        Query queryReference = new Query();
//        queryReference.addCriteria(Criteria.where("email").exists(true)); // email must exist
//        queryReference.addCriteria(Criteria.where("email").ne(null).ne(""));
        queryReference.addCriteria(Criteria.where("email").regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\\\.[a-zA-Z]{2,6}$")); // email must be a valid email
        queryReference.addCriteria(Criteria.where("yourMoodAnalysis").is(true)); // Opted for Mood analysis = true

//        Implementing OR operations

//        Criteria criteriaReference = new Criteria();
//        queryReference.addCriteria(criteriaReference.orOperator(
//                Criteria.where("email").exists(true),
//                Criteria.where("yourMoodAnalysis").is(true)
//        ));


//        How to execute these queries?
//        We can execute these queries by using the reference of MongoTemplate class
        List<User> usersReferences = mongoTemplateReference.find(queryReference, User.class); // We need to find the output by implementing all of these criteria & returns the user.
//        We also need to tell the mongo-template that in which class we need to use these query.
        return usersReferences;
    }


    /*
        Since we are writing each criteria one by one therefore And operation is automatically implemented. We can also implement or Operation.
     */



}
