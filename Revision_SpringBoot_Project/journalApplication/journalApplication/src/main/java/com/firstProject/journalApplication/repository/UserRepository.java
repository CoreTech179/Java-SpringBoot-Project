package com.firstProject.journalApplication.repository;

import com.firstProject.journalApplication.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, ObjectId> {
    public Optional<User> findByUsername(String username);
//    Here mongoDb automatically generates the query by looking at the method name
    void deleteByUsername(String username);
}
