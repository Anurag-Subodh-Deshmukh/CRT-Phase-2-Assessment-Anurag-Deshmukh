// Q13 — Circuit Breaker with Resilience4j @CircuitBreaker
// ---------------------------------------------------------
// Concept explanation is in README.txt.

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PaymentClientService {

    @Autowired
    private RestTemplate restTemplate;

    /**
     * Calls the external payment-service.
     * If the circuit is OPEN (too many failures), the fallback method is invoked
     * instead of attempting the HTTP call.
     *
     * @CircuitBreaker:
     *   name       — matches a circuit breaker instance configured in application.yml
     *   fallbackMethod — the method to call when the circuit is open or the call fails
     */
    @CircuitBreaker(name = "paymentService", fallbackMethod = "paymentFallback")
    public PaymentResponse processPayment(PaymentRequest request) {
        return restTemplate.postForObject(
                "http://payment-service/api/payments",
                request,
                PaymentResponse.class);
    }

    /**
     * Fallback method — must have the same return type as the primary method
     * and accept a Throwable as the last parameter.
     */
    public PaymentResponse paymentFallback(PaymentRequest request, Throwable ex) {
        System.out.println("Payment service unavailable: " + ex.getMessage());
        // Return a safe default response instead of propagating the failure
        return new PaymentResponse("FAILED", "Payment service is currently unavailable. Please try later.");
    }
}


// application.yml resilience4j configuration (add to your YAML):
/*
resilience4j:
  circuitbreaker:
    instances:
      paymentService:
        registerHealthIndicator: true
        slidingWindowSize: 10           # evaluate last 10 calls
        failureRateThreshold: 50        # open if >= 50% fail
        waitDurationInOpenState: 10s    # stay open for 10 seconds before trying again
        permittedNumberOfCallsInHalfOpenState: 3
*/
