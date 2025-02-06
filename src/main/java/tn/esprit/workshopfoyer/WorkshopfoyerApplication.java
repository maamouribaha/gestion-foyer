package tn.esprit.workshopfoyer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class WorkshopfoyerApplication {

    public static void main(String[] args) {
        SpringApplication.run(WorkshopfoyerApplication.class, args);
    }

}
