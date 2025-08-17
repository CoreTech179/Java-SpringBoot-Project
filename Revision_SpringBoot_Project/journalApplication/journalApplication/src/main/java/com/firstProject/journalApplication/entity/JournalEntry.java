package com.firstProject.journalApplication.entity;

import com.firstProject.journalApplication.enums.Mood;
import lombok.Getter;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Date;

// Q. What does @Document annotation do ?
// --> Spring will save the objects of the JournalEntry class inside a MongoDB database called "journalDb" within a collection (i.e. Table) called journal_entries.
@Component
@Document(collection="journal_entries")
@Getter
@Setter
public class JournalEntry {

//    A Journal must have these fields (i.e. id, title, content & date)

//    Since "id" is a primary key inside the journalDb database & it is unique everytime, therefore we need to annotate the field "id" as @ID
    @Id
    private ObjectId id;
//    Since mongoDB stores the field "id" as Datatype "ObjectID" therefore if filed "id" is not explicitly inserted as a String Value then MongoDb uses its default DataType as "ObjectId" to represent the field "id". Therefore, to overcome the conflict we are changing the Datatype as "ObjectId".
    private String title, content;
    private LocalDateTime date;
    private Mood yourMood;

//    Here we are seeing that for these fields we have to write getters and setter manually but we want that spring will generate these getters and setters automatically & it is hidden also.For that we use Lombok

//    public LocalDateTime getDate() {
//        return date;
//    }
//
//    public void setDate(LocalDateTime date) {
//        this.date = date;
//    }
//
//    public ObjectId getId() {
//        return id;
//    }
//
//    public String getContent() {
//        return content;
//    }
//
//    public String getTitle() {
//        return title;
//    }
//
//    public void setId(ObjectId id) {
//        this.id = id;
//    }
//
//    public void setTitle(String title) {
//        this.title = title;
//    }
//
//    public void setContent(String content) {
//        this.content = content;
//    }
}
