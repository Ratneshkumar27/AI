package Campus.example.Campus_Cover;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(
    scanBasePackages = "Campus.example.Campus_Cover"
)
public class CampusCoverAiApplication {

    public static void main(String[] args) {
        System.out.println("Starting CampusCoverAiApplication...");
        SpringApplication.run(CampusCoverAiApplication.class, args);
    }
}