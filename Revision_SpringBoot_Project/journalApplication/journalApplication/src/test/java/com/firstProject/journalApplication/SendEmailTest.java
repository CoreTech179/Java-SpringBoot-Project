package com.firstProject.journalApplication;

import com.firstProject.journalApplication.services.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SendEmailTest {


    @Autowired
    private EmailService emailServiceReference;

    @Test
    public void testSendMail(){
        emailServiceReference.sendEmail("deepmicrosoft2022@gmail.com", "Testing Java Mail Sender of Spring Boot",
                "Hi App kaise ho ?");
    }

}
