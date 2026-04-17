package com.example.tickets;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class TicketsApplication {
    Logger logger = LoggerFactory.getLogger(TicketsApplication.class);

    @Autowired
    Environment environment;

	public static void main(String[] args) {
		SpringApplication.run(TicketsApplication.class, args);
	}

    @Bean
    public CommandLineRunner commandLineRunner(){
        return (args) -> {
            logger.info("databse url is : {}", environment.getProperty("spring.datasource.url"));
            logger.info("databse username is : {}", environment.getProperty("spring.datasource.username"));
            logger.info("databse password is : {}", environment.getProperty("spring.datasource.password"));
            logger.info("databse driver is : {}", environment.getProperty("spring.datasource.driver-class-name"));
        };
    }

}

/*
    1. add init db file
    2. secrets for docker compose
    3. save those files
 */