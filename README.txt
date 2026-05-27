============================================================
  CAMPUS RECRUITMENT TRAINING — PHASE 2
  POST-ASSESSMENT — THEORETICAL ANSWERS
============================================================

------------------------------------------------------------
Q1 — PREDICT THE OUTPUT  [Section A, 4M]
------------------------------------------------------------
Output (in order):
  1. Constructor called
  2. Init called

Reasons:
  1. "Constructor called"  — Spring creates the bean by calling its
     no-arg constructor first, before any injection or lifecycle hooks.
  2. "Init called"         — After the bean is fully constructed and
     all dependencies are injected, Spring calls every method annotated
     with @PostConstruct exactly once.

------------------------------------------------------------
Q4 — MISSING ANNOTATION ON transfer()  [Section A, 3M]
------------------------------------------------------------
Annotation to add:
  @Transactional

Why it is needed (2 lines):
  @Transactional wraps the entire method in a single database
  transaction, so both save() calls either succeed together or
  both roll back together.

What happens if it is missing:
  If repo.save(from) succeeds but repo.save(to) then throws an
  exception, the debit has already been committed while the credit
  has not — leaving the accounts in an inconsistent state (money
  disappears from the system).

------------------------------------------------------------
Q6a — WHAT THE JWT FILTER DOES  [Section A, 5M — part a]
------------------------------------------------------------
The filter reads the Authorization header from every incoming HTTP
request, extracts the JWT token that follows the "Bearer " prefix,
and uses JwtUtil to parse the username from the token.

If a valid username is found, it constructs a
UsernamePasswordAuthenticationToken and places it into Spring
Security's SecurityContextHolder, marking the current request as
authenticated for the rest of the filter chain.

------------------------------------------------------------
Q8 — N+1 QUERY PROBLEM  [Section B, 4M — concept part]
------------------------------------------------------------
Definition (in own words):
  The N+1 problem occurs when JPA issues 1 query to fetch a list of
  parent entities and then fires N additional queries — one per
  parent — to lazily load a related collection.  For 10 orders that
  each have an items list, you get 1 + 10 = 11 queries instead of 1.

Most common cause:
  A @OneToMany or @ManyToOne relationship is mapped with the default
  FetchType.LAZY.  When the collection is accessed inside a loop,
  Hibernate hits the database once per parent.

Fix (one line of code — see also Q8_NPlus1Fix.java):
  @Query("SELECT o FROM Order o JOIN FETCH o.items")

------------------------------------------------------------
Q11 — CONSOLE SHOWS 11 SQL QUERIES  [Section B, 3M — concept part]
------------------------------------------------------------
Problem name: N+1 Query Problem

Line that causes it:
  System.out.println(o.getItems().size());
  — calling getItems() on each lazily-loaded Order triggers one
    extra SELECT per order.

One-line fix:
  Add  @Query("SELECT o FROM Order o JOIN FETCH o.items")
  to the repository's findAll equivalent (see Q11_OrderFix.java).

------------------------------------------------------------
Q13 — WHAT IS A CIRCUIT BREAKER  [Section C, 5M — concept part]
------------------------------------------------------------
A Circuit Breaker is a resilience pattern that wraps calls to an
external service and monitors their success/failure rate.

Why it is needed:
  In a distributed system, a slow or failing downstream service
  (e.g. payment-service) can cause threads to block and cascade
  failures across the caller.  The circuit breaker detects repeated
  failures and "opens" the circuit — immediately returning a fallback
  response without even attempting the call — until the downstream
  service recovers.

States: CLOSED (normal) → OPEN (failing, use fallback) →
        HALF_OPEN (testing recovery) → CLOSED again.

See Q13_PaymentService.java for the Resilience4j implementation.

------------------------------------------------------------
Q14 — WHAT IS AN API GATEWAY  [Section C, 6M — concept part]
------------------------------------------------------------
An API Gateway is a single entry-point server that sits in front of
all microservices and routes incoming client requests to the correct
downstream service.

Two benefits:
  1. Single URL for the frontend — React (or any client) only needs
     to know one host; routing is handled centrally.
  2. Cross-cutting concerns in one place — authentication, rate
     limiting, logging, and CORS can be applied globally without
     duplicating code in every service.

See Q14_gateway_application.yml for the Spring Cloud Gateway config.

------------------------------------------------------------
Q15 — WHAT IS SERVICE DISCOVERY  [Section C, 4M — concept part]
------------------------------------------------------------
Service Discovery is a mechanism by which microservices register
themselves with a central registry at startup and look up other
services by name rather than hard-coded IP addresses.

Why hard-coded IPs are a problem:
  Container IPs change on every restart/redeploy; manual updates are
  error-prone and do not support dynamic horizontal scaling.

Tool used in class: Netflix Eureka (Spring Cloud Netflix)

How it works:
  Each service registers with Eureka on startup.  A
  @LoadBalanced RestTemplate (or Feign client) resolves logical names
  like "http://order-service/..." to actual IPs via Eureka at
  call-time.

See Q15_ServiceDiscoveryConfig.java for the bean configuration.

------------------------------------------------------------
Q16 — SPLITTING MONOLITH INTO MICROSERVICES  [Section C, 6M]
------------------------------------------------------------
(a) Three benefits of splitting:
  1. Independent deployment — each service (User, Order, Product)
     can be released, scaled, and updated without touching the others.
  2. Technology flexibility — each team can choose its own stack,
     database, or runtime as appropriate.
  3. Fault isolation — a crash in ProductService does not bring down
     UserService or OrderService.

(b) Two challenges:
  1. Distributed system complexity — inter-service communication
     introduces network latency, partial failures, and the need for
     patterns like Circuit Breaker and retries.
  2. Data consistency — each service owns its own database, so
     cross-service transactions require eventual consistency or Saga
     patterns instead of simple ACID transactions.

(c) How Eureka + API Gateway work together for a React frontend:
  Every microservice (user-service, order-service, product-service)
  registers itself with the Eureka server at startup.  The API
  Gateway is also a Eureka client and uses load-balanced routing
  (lb://service-name) to resolve service names via the registry at
  request time.  The React frontend sends ALL requests to the single
  Gateway URL (e.g. https://api.myapp.com).  The Gateway matches the
  path prefix (/api/users, /api/orders, /api/products) and forwards
  each request to the correct microservice, with Eureka supplying the
  current IP and port dynamically — no hard-coded addresses anywhere.

------------------------------------------------------------
Q18 — @Mock vs @MockBean  [Section D, 4M — concept part]
------------------------------------------------------------
@Mock (Mockito):
  Creates a pure Mockito mock entirely in memory, with no Spring
  application context loaded.  Used in lightweight unit tests
  annotated with @ExtendWith(MockitoExtension.class).  Fast and
  isolated — suitable for testing a single class.

@MockBean (Spring Boot Test):
  Creates a Mockito mock AND registers it as a Spring bean, replacing
  the real bean in the ApplicationContext.  Used in integration tests
  that load the full (or partial) Spring context via @SpringBootTest
  or @WebMvcTest.  Slower because the context must start up, but
  necessary when the class under test depends on Spring wiring.

When to use each:
  Use @Mock when you are unit-testing a single service/component in
  isolation.  Use @MockBean when you need Spring MVC, security, or
  other framework machinery to be active during the test.

Example of @MockBean usage: see Q18_MockBeanExample.java

============================================================
  END OF README
============================================================
