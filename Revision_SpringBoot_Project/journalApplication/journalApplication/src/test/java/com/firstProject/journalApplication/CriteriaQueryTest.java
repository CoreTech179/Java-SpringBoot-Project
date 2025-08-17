package com.firstProject.journalApplication;

import com.firstProject.journalApplication.entity.User;
import com.firstProject.journalApplication.repository.DbAccessByUsingQueryAndCriteria;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class CriteriaQueryTest {

    @Autowired
    private DbAccessByUsingQueryAndCriteria dbAccessByUsingQueryAndCriteriaReference;

    @Test
    public void testQuery(){
        dbAccessByUsingQueryAndCriteriaReference.getAllUsersWhoOptForMoodAnalysis();
    }
}
