package com.docker.demo;

import org.apache.logging.log4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DockerKubernetExampleApplication {
static org.slf4j.Logger log = LoggerFactory.getLogger(DockerKubernetExampleApplication.class);
	public static void main(String[] args) {
		log.info("Application Started...");
		SpringApplication.run(DockerKubernetExampleApplication.class, args); 
	}

}
