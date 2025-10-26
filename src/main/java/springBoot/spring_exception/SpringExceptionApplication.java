package springBoot.spring_exception;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//Above annotation works same as@Configuration ,@ComponentScan, @EnableAutoConfiguration
public class SpringExceptionApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringExceptionApplication.class, args);
	}

}
