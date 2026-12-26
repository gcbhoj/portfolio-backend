package com.bhoj.portfolio.bootstrap;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.bhoj.portfolio.beans.ProfileViews;
import com.bhoj.portfolio.beans.User;
import com.bhoj.portfolio.repository.ProfileViewsRepo;
import com.bhoj.portfolio.repository.UserRepo;

import lombok.AllArgsConstructor;


@Component
@AllArgsConstructor
public class Bootstrap implements CommandLineRunner {
	
	private UserRepo userRepo;
	private ProfileViewsRepo profileViewsRepo;

	@Override
	public void run(String... args) throws Exception {
		
		User user = new User("123","Hello World");
		
		userRepo.save(user);
		
        ProfileViews views = new ProfileViews(
                UUID.randomUUID().toString(),
                12.0035,
                13.0026,
                1L,
                LocalDate.parse("2025-10-15"),
                LocalTime.parse("19:00")
            );

            profileViewsRepo.save(views);
		
		
		
	}

}
