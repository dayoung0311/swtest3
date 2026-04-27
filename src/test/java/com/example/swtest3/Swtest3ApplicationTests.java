package com.example.swtest3;

import com.example.swtest3.user.User;
import com.example.swtest3.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class Swtest3ApplicationTests {

	@LocalServerPort
	int port;

	@Autowired
	TestRestTemplate restTemplate;

	@Autowired
	UserRepository userRepository;

	@BeforeEach
	void setUp() {
		userRepository.deleteAll();
	}

	@Test
	void 유저를_등록함() {
		User user = new User("이다영", "dyl@naver.com");

		ResponseEntity<User> response = restTemplate.postForEntity(
				"/users",
				user,
				User.class
		);

		assertEquals(HttpStatus.CREATED, response.getStatusCode());
		assertNotNull(response.getBody().getId());
		assertEquals("이다영", response.getBody().getName());
	}

	@Test
	void 저장된_유저를_id로_조회함() {
		User saved = userRepository.save(new User("이다영", "dyl@naver.com"));

		ResponseEntity<User> response = restTemplate.getForEntity(
				"/users/" + saved.getId(),
				User.class
		);

		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertNotNull(response.getBody().getId());
		assertEquals("이다영", response.getBody().getName());
	}

	@Test
	void 존재하지_않는_유저_조회시_404반환함() {
		ResponseEntity<String> response = restTemplate.getForEntity(
				"/users/999",
				String.class
		);

		assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
	}

	@Test
	void 포트_확인() throws InterruptedException{
		System.out.println("접속 가능한 포트: " + port);

		Thread.sleep(300000);
	}
}
