package com.firstProject.journalApplication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.MongoTransactionManager;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@EnableTransactionManagement
@EnableScheduling
public class JournalApplication {

	public static void main(String[] args) {
		SpringApplication.run(JournalApplication.class, args);
	}

	@Bean
	public PlatformTransactionManager add(MongoDatabaseFactory dbFactory){
		return new MongoTransactionManager(dbFactory);
	}
//	Here @Bean before a method means: Hey! Spring, please run this method once, and store the returned object in your IOC container for future use.
//	Since MongoTransactionManager extends  PlatformTransactionManager therefore we can make an Object of  MongoTransactionManager & return it. PlatformTransactionManager is the Parent class & MongoTransactionManager is the Child class

/*
	It is like

	class Animal{
	}

	class Dog extends Animal{
	}

	& we are making an Object of Dog class using its Parent reference
	i.e. Animal ref = new Dog();
 */

	@Bean
	public RestTemplate restTemplate(){
		return new RestTemplate();
//		Creates an Object of RestTemplate class & returns its reference.
	}

}
