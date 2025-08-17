package com.firstProject.journalApplication.entity;

import com.firstProject.journalApplication.enums.Mood;
import lombok.Data;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
@Document(collection="users")
@Getter
@Setter
// We can replace these @Getter & @Setter annotations by a single annotation (i.e. @Data annotation)
// This @Data annotation is equivalent to @Getter, @Setter, @Equals,...,etc.
//@Data
public class User {
    @Id
    private ObjectId id; // field "id" is the primary key here
    @Indexed(unique = true)
    @NonNull
    private String username;
//  By using this @Indexed annotation with (unique = true) the searching will be faster on that particular field and also ensures that the values inside that field is unique.
//  While using this annotation we have to also write this statement inside application properties folder = spring.data.mongodb.auto-index-creation=true
    @NonNull
    private String password; // This password field also must be not null.

    private String email;
    private boolean yourMoodAnalysis;

    @DBRef
    private List<JournalEntry> userJournalEntriesReferences = new ArrayList<>();
//    This @DBRef annotation says that this particular List will only store all the references of each Journal Entry created by a particular user. But the Journal Entries will be stored in some other collection. This list will just keep all the references of those Entries.

    private List<String> roles;
}
