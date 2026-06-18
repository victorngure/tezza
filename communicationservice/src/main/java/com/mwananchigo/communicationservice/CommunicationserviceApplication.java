package com.mwananchigo.communicationservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.mwananchigo.communicationservice.dao")
@EnableScheduling
public class CommunicationserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CommunicationserviceApplication.class, args);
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
