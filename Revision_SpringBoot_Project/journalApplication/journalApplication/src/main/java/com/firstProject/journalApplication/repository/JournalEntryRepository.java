package com.firstProject.journalApplication.repository;

import com.firstProject.journalApplication.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalEntryRepository extends MongoRepository<JournalEntry, ObjectId> {



    /*
        Q. What is MongoRepository ?

        --> Basically MongoRepository is an interface in java that provides some predefined functions to perform basic CURD operations.

        --> This interface is a generic type therefore we need to provide its Type & it expects a <Key, Value> DataType.

        --> Key (K) represents, where we need to perform the CURD operations & what is its Type.
        --> Here we are going to perform the CURD operations on the JournalEntry class Reference therefore its Type is JournalEntry.

        --> Value (V) represents primary key & what is its Type (i.e. In our case field "id" inside the JournalEntry class is our Primary key & it's dataType is defined as ObjectId inside the Journal Entry class because MongoDB automatically creates ID with DataType as "ObjectId" if "id" is not provided while creating a Journal)
     */

}
