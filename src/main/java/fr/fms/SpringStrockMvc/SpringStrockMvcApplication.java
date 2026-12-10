package fr.fms.SpringStrockMvc;

import fr.fms.SpringStrockMvc.dao.CategoryRepository;
import fr.fms.SpringStrockMvc.service.CreateData;
import fr.fms.SpringStrockMvc.dao.ArticleRepository;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.boot.builder.SpringApplicationBuilder;

@SpringBootApplication
public class SpringStrockMvcApplication {

	/**
	 * Main entry point for the Spring Shop JPA application.
	 *
	 * <p>This class is detected and configured by Spring Boot. By implementing
	 * {@link CommandLineRunner}, it can run initialization logic after the
	 * application context has been loaded.</p>
	 */
	@SpringBootApplication
	public class SpringShopJpaApplication implements CommandLineRunner {
		private final ArticleRepository articleRepository;

		private final CategoryRepository categoryRepository;

		public SpringShopJpaApplication(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
			this.articleRepository = articleRepository;
			this.categoryRepository = categoryRepository;
		}

		/**
		 * Starts the Spring Boot application.
		 *
		 * <p>Loads values from a {@code .env} file, if one is available, and adds them
		 * as system properties only when the same key is not already defined as a
		 * system property or environment variable. Then it launches the application
		 * with the database startup initializer.</p>
		 *
		 * @param args command-line arguments passed to the application
		 */
		public static void main(String[] args) {
			try {
				// Configure dotenv to ignore a missing .env file, then load its entries.
				Dotenv dotenv = Dotenv.configure()
						.ignoreIfMissing()
						.load();

				// Process each key-value pair loaded from the .env file.
				dotenv.entries().forEach(entry -> {
					// Use the .env value only if neither a Java system property nor
					// an operating-system environment variable already defines this key.
					if (System.getProperty(entry.getKey()) == null
							&& System.getenv(entry.getKey()) == null) {
						// Make the .env value available as a Java system property.
						System.setProperty(entry.getKey(), entry.getValue());
					}
				});

				// Build and start the Spring Boot application, registering the
				// database startup initializer before running it with the supplied arguments.
				new SpringApplicationBuilder(SpringShopJpaApplication.class)
						.initializers(new DbStartUpInitializer())
						.run(args);

			} catch (Throwable e) {
				// Print the error message to standard error and exit with a failure status.
				System.err.println(e.getMessage());
				System.exit(1);
			}
		}

		@Override
		public void run(String... args) throws Exception {
			System.out.println("Lancement du run SpringShopJpaApplication");

			System.out.println("---------------");
			CreateData createData = new CreateData(articleRepository, categoryRepository);
			createData.runInit();


			System.out.println("Fin du run SpringShopJpaApplication");
		}
	}
}