package org.burgosleo.githubcopilotdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableMongoRepositories
public class GithubCopilotDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(GithubCopilotDemoApplication.class, args);
    }

}
