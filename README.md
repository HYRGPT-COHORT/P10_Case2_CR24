Issue Tracking System (ITS) - Microservices

Overview
This project is a Java 21, Spring Boot microservices-based Issue Tracking System.
It uses service discovery (Eureka), an API gateway, and domain services for users, projects, and issues.

Tech Stack
- Java 21
- Spring Boot 4.0.3
- Spring Cloud 2025.1.0
- Spring Cloud Netflix Eureka
- Spring Cloud Gateway (WebMVC)
- Spring Data JPA
- MySQL
- OpenFeign (service-to-service calls)
- RestTemplate with @LoadBalanced (service-to-service calls)
- springdoc-openapi (Swagger UI)
- Maven Wrapper (mvnw / mvnw.cmd)

Inter-service Communication
- user-service -> issue-service: uses OpenFeign client to fetch issues by assignee/owner.
- project-service -> issue-service: uses OpenFeign client to fetch/delete project issues.
- user-service -> project-service: uses RestTemplate to call /api/projects/owner/{ownerId}.
- RestTemplate bean is load-balanced using Eureka service discovery.

Project Structure
- service-discovery  -> Eureka Server
- api-gateway        -> API Gateway / entry point
- user-service       -> User domain service
- project-service    -> Project domain service
- issue-service      -> Issue domain service

Default Ports
- service-discovery: 8761
- api-gateway: 8080
- user-service: 8081
- project-service: 8082
- issue-service: 8083

Prerequisites
1. JDK 21 installed and JAVA_HOME set.
2. MySQL running on localhost:3307.
3. Create these databases in MySQL:
   - user-service
   - project-service
   - issue-service
4. Maven is not required globally (wrapper is included).

Current DB Credentials (from properties)
- username: root
- password: root

How to Run (Windows PowerShell)
Start each service in this order in separate terminals:

1) Service Discovery
cd service-discovery
.\mvnw.cmd spring-boot:run

2) API Gateway
cd api-gateway
.\mvnw.cmd spring-boot:run

3) User Service
cd user-service
.\mvnw.cmd spring-boot:run

4) Project Service
cd project-service
.\mvnw.cmd spring-boot:run

5) Issue Service
cd issue-service
.\mvnw.cmd spring-boot:run

Service URLs
- Eureka Dashboard: http://localhost:8761
- API Gateway Base URL: http://localhost:8080

Gateway Route Prefixes
- /api/users/**     -> user-service
- /api/projects/**  -> project-service
- /api/issues/**    -> issue-service

Swagger / API Docs
Each domain service exposes Swagger UI:
- user-service: http://localhost:8081/swagger-ui.html
- project-service: http://localhost:8082/swagger-ui.html
- issue-service: http://localhost:8083/swagger-ui.html

Actuator
Management endpoints are enabled on services (exposure set to * in properties).

Build and Test
From each service folder:
- Build: .\mvnw.cmd clean package
- Test:  .\mvnw.cmd test

Notes
- JPA ddl-auto is set to update.
- Services register with Eureka and are routed through API Gateway.
- If ports or DB credentials change, update each service's application.yml/application.properties.
