package com.mwananchigo.auditservice;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;

@SpringBootApplication
@EnableRabbit
public class AuditserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuditserviceApplication.class, args);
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
