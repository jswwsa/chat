package com.mogi.chat;

import com.mogi.chat.entity.User;
import com.mogi.chat.repository.UserRepository;
import com.mogi.chat.type.Role;
import com.mogi.chat.type.RoleDept;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ChatApplication {

	private final UserRepository userRepository;

    public ChatApplication(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public static void main(String[] args) {
		SpringApplication.run(ChatApplication.class, args);
	}

	@PostConstruct
	public void init() {
		if (userRepository.findAll().isEmpty()) {

			User user = new User();
			user.setName("jung");
			user.setPassword("1234");
			user.setRole(Role.ROLE_CUSTOMER);
			user.setRoleDept(RoleDept.ROLE_BRANCH);
			userRepository.save(user);

			User user1 = new User();
			user1.setName("jung1");
			user1.setPassword("1234");
			user1.setRole(Role.ROLE_MANAGER);
			user1.setRoleDept(RoleDept.ROLE_BRANCH);
			userRepository.save(user1);

			User user2 = new User();
			user2.setName("jung2");
			user2.setPassword("1234");
			user2.setRole(Role.ROLE_MANAGER);
			user2.setRoleDept(RoleDept.ROLE_BRANCH);
			userRepository.save(user2);

			User user3 = new User();
			user3.setName("jung3");
			user3.setPassword("1234");
			user3.setRole(Role.ROLE_ADMIN);
			user3.setRoleDept(RoleDept.ROLE_HQ);
			userRepository.save(user3);
		}
	}
}
