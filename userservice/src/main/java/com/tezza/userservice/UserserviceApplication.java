package com.tezza.userservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class UserserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserserviceApplication.class, args);
	}

	@EventListener(ApplicationReadyEvent.class)
	public void logStartup(ApplicationReadyEvent event) {
		Environment env = event.getApplicationContext().getEnvironment();
		String port = env.getProperty("local.server.port", "8080");

		System.out.println(
				"\n\n" +
						"███████╗██╗   ██╗ ██████╗ ██████╗███████╗███████╗███████╗\n" +
						"██╔════╝██║   ██║██╔════╝██╔════╝██╔════╝██╔════╝██╔════╝\n" +
						"███████╗██║   ██║██║     ██║     █████╗  ███████╗███████╗\n" +
						"╚════██║██║   ██║██║     ██║     ██╔══╝  ╚════██║╚════██║\n" +
						"███████║╚██████╔╝╚██████╗╚██████╗███████╗███████║███████║\n" +
						"╚══════╝ ╚═════╝  ╚═════╝ ╚═════╝╚══════╝╚══════╝╚══════╝\n\n" +
						"  Application is now running on port: " + port + "\n"
		);
	}
}
