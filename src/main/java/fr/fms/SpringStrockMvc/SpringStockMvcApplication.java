package fr.fms.SpringStrockMvc;

import fr.fms.SpringStrockMvc.service.CreateData;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.filter.CommonsRequestLoggingFilter;

/**
 * Main entry point for the Spring Shop JPA application.
 */
@SpringBootApplication
public class SpringStockMvcApplication {

    /**
     * Loads optional environment variables from {@code .env} and starts Spring Boot.
     *
     * @param args command-line arguments passed to the application
     */
    public static void main(String[] args) {
        try {
            // Configure dotenv so a missing .env file does not fail startup, then load entries
            Dotenv dotenv = Dotenv.configure()
                    .ignoreIfMissing()
                    .load();

            // Register each .env entry as a JVM system property only if not already set
            dotenv.entries().forEach(entry -> {
                // Respect explicit system properties and OS environment variables first
                if (System.getProperty(entry.getKey()) == null
                        && System.getenv(entry.getKey()) == null) {
                    System.setProperty(entry.getKey(), entry.getValue());
                }
            });
        } catch (Exception e) {
            // Log malformed or unreadable .env errors without aborting startup
            System.err.println("Erreur lors du chargement du fichier .env :");
            e.printStackTrace();
        }

        SpringApplication.run(SpringStockMvcApplication.class, args);
    }

    @Bean
    CommandLineRunner initRunner(CreateData createData) {
        return args -> {
            System.out.println("Lancement du run SpringStockMvcApplication");
            System.out.println("---------------");
            createData.runInit();
            System.out.println("Fin du run SpringStockMvcApplication");
        };
    }

    @Bean
    public CommonsRequestLoggingFilter requestLoggingFilter() {
        CommonsRequestLoggingFilter filter = new CommonsRequestLoggingFilter();
        filter.setIncludeQueryString(true);
        filter.setIncludePayload(true);
        filter.setMaxPayloadLength(1000);
        filter.setIncludeHeaders(false);
        filter.setAfterMessagePrefix("REQUEST DATA: ");
        return filter;
    }
}