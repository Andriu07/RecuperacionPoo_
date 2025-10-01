package recuPOO_20240349_AndreaSerrano.APIRecuPOO;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import static org.hibernate.internal.util.collections.ArrayHelper.forEach;

@SpringBootApplication
public class ApiRecuPooApplication {

	public static void main(String[] args) {
		Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
		dotenv.entries().forEach(entry -> System.setProperty(entry.getKey(),entry.getValue()));
		SpringApplication.run(ApiRecuPooApplication.class, args);
	}

}
