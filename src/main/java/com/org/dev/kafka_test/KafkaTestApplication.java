package com.org.dev.kafka_test;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class KafkaTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafkaTestApplication.class, args);
	}

    @Bean
    public CommandLineRunner testKafka(KafkaProducerService kafkaProducerService) {
        return args -> kafkaProducerService.sendMessage("this is Spring Boot application");
    }

}
