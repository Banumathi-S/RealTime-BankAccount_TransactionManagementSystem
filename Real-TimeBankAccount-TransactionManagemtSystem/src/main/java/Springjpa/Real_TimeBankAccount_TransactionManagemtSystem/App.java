package Springjpa.Real_TimeBankAccount_TransactionManagemtSystem;




import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
    "Springjpa.Real_TimeBankAccount_TransactionManagemtSystem",
    "controller",
    "service",
    "repository",
    "model"
})
// Indha rendu annotation-um repository-ah kandu pudika help pannum
@EnableJpaRepositories(basePackages = "repository") 
@EntityScan(basePackages = "model")
public class App {

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
        
        System.out.println("Spring Boot is running successfully!");
    }
}