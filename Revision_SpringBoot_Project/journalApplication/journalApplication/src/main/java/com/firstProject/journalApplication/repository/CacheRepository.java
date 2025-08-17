package com.firstProject.journalApplication.repository;

import com.firstProject.journalApplication.entity.Cache;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CacheRepository extends MongoRepository<Cache, ObjectId> {
//    This interface is used to retrieve the URL from the db & Other configurations as per requirement.
}
