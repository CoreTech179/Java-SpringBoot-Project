package com.firstProject.journalApplication.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
@Document(collection = "config-journal-app")
public class Cache {

    private String key, value;

}
