# demo-bank-aml-screening-service

AML screening service.

Consumes payment events, simulates sanctions/PEP screening,
and publishes an async decision.

Tech:
- Spring Boot 3
- Java 21
- Kafka consumer + producer

## Run
mvn spring-boot:run
