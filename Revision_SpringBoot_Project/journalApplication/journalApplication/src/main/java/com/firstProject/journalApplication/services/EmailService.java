package com.firstProject.journalApplication.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class EmailService {

    @Autowired
    private JavaMailSender javaMailSenderReference;
//    Initially it is null right now because we haven't provided the implementation for it inside the YML file. So let's add configurations for java mail sender.

//    Now we have added all the required configurations

    public void sendEmail(String to, String subject, String body){
//        How to send an email?
//        --> for that we use the reference of "SimpleMailMessage class"
        try{
            SimpleMailMessage simpleMailMessageReference = new SimpleMailMessage();
            simpleMailMessageReference.setTo(to);
            simpleMailMessageReference.setSubject(subject);
            simpleMailMessageReference.setText(body);
            javaMailSenderReference.send(simpleMailMessageReference);

        }catch (Exception e) {
            log.error("Exception occurred while sending an email! ", e);
        }
    }

}
