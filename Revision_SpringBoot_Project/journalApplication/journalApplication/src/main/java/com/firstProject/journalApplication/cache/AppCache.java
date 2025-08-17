package com.firstProject.journalApplication.cache;

import com.firstProject.journalApplication.entity.Cache;
import com.firstProject.journalApplication.repository.CacheRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AppCache {

    public Map<String, String> cacheMap;

    /*
        Q. What is cache? Why do we need it?
        --> Basically cache is just like a temporary memory where we store recently used data.
        --> Cache is mainly used to store frequently used data or a data that we don't change.

        Q. What is the use of @PostConstruct annotation?
        --> Basically this annotation is used when we need to call a particular method just after creating a bean of a particular class.
     */

    @Autowired
    private CacheRepository cacheRepositoryReference;

    @PostConstruct
    public void cacheInitialization(){
//        Now since we are getting the URL from the db therefore there is some extra time is required. Therefore, we are using the fanda of App cache (i.e. We will fetch all the key-value pairs from the db & store it inside this "cacheMap"). As a result now we are not using the mongoDb to fetch that particular URL from db, now we are using this in-memory storage which is comparatively faster.
        cacheMap = new HashMap<>(); // Creates an empty Hashmap then load all the data from the db
        List<Cache> cacheClassReferences = cacheRepositoryReference.findAll();
        for(Cache reference: cacheClassReferences){
            cacheMap.put(reference.getKey(), reference.getValue());
        }
    }

}
