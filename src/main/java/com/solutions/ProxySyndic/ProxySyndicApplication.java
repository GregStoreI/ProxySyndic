package com.solutions.ProxySyndic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication(scanBasePackages = {"com.solutions.ProxySyndic"})
@EnableAsync
@ComponentScan({"com.solutions.ProxySyndic.resource","com.solutions.ProxySyndic.service"})
@EntityScan("com.solutions.ProxySyndic.domain")
@EnableJpaRepositories("com.solutions.ProxySyndic.repository")
public class ProxySyndicApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProxySyndicApplication.class, args);
	}
}
