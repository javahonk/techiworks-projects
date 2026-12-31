package demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PeopleApp {
    public static void main(String[] args) {
        SpringApplication.run(PeopleApp.class, args);
    }

    @Bean
    CommandLineRunner show(PersonRepository people) {
        return args -> {
            long id = people.add("Mary", "Kay", "Edison");
            people.add("Omar", "Diaz", "Edison");
            System.out.println("Edison:       " + people.findByCity("Edison"));
            System.out.println("find " + id + ":       " + people.findById(id));
            System.out.println("delete " + id + ":     " + people.delete(id));
            System.out.println("delete again: " + people.delete(id));
            System.out.println("find " + id + ":       " + people.findById(id));
        };
    }
}
