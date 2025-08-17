package com.firstProject.journalApplication;

import com.firstProject.journalApplication.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class JournalApplicationTests {

	@Autowired
	private UserRepository userRepositoryReference;

	@Test
	public void TestAnything() {
		assert(userRepositoryReference.findByUsername("Ram").isPresent());
	}

}
