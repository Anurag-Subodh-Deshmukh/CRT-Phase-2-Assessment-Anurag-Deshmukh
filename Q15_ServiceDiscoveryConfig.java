// Q15 — @LoadBalanced RestTemplate Bean for Service Discovery
// ------------------------------------------------------------
// Concept explanation is in README.txt.
// Tool used in class: Netflix Eureka (spring-cloud-starter-netflix-eureka-client)
//
// @LoadBalanced tells Spring to wrap the RestTemplate with a
// load-balancer interceptor that resolves logical service names
// (e.g. "http://order-service/...") to real host:port using the
// Eureka registry at call-time.

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfig {

    @Bean
    @LoadBalanced   // <-- enables Eureka-based service-name resolution
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}


// Usage example — no hard-coded IP needed:
//
// @Autowired RestTemplate restTemplate;
//
// String result = restTemplate.getForObject(
//     "http://order-service/api/orders",   // "order-service" resolved by Eureka
//     String.class);
