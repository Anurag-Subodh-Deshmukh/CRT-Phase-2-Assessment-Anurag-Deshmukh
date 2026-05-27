// Q12 — Main class annotation to enable Eureka client registration
// -----------------------------------------------------------------

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;

@SpringBootApplication
@EnableEurekaClient    // <-- required annotation (or @EnableDiscoveryClient)
public class ProductServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
    }
}

// Note: In Spring Cloud 2021.0+ (Eureka 3.x) @EnableEurekaClient is auto-applied
// when spring-cloud-starter-netflix-eureka-client is on the classpath.
// Keeping the annotation is still valid and makes intent explicit.
