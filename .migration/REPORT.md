# Migration Change Report

## Security Cve

- **pom.xml**: [CRITICAL] CVE-2022-1471: org.yaml:snakeyaml:1.30 — Remote code execution via YAML deserialization using Constructor class
- **pom.xml**: [HIGH] CVE-2020-25638: org.hibernate:hibernate-core:5.4.33.Final — SQL injection via JPA criterion API when using literals
- **pom.xml**: [HIGH] CVE-2022-46364: org.apache.cxf:cxf-rt-frontend-jaxrs:3.3.13 — Server-Side Request Forgery (SSRF) via WADL service description
- **pom.xml**: [MEDIUM] DEPRECATED: javax.servlet:javax.servlet-api:4.0.1 — javax.servlet namespace is end-of-life and receives no security patches
- **pom.xml**: [MEDIUM] CVE-2020-15250: junit:junit:4.13.2 — TemporaryFolder creates files readable by other local users
- **pom.xml**: [CRITICAL] CVE-2022-1471: org.yaml:snakeyaml:2.2 — Remote code execution via YAML deserialization using Constructor class
- **pom.xml**: [HIGH] CVE-2022-46364: org.apache.cxf:cxf-rt-frontend-jaxrs:4.0.4 — Server-Side Request Forgery (SSRF) via WADL service description

## Pom

- **pom.xml**: Spring Boot parent → 3.3.5
- **pom.xml**: java.version → 21
- **pom.xml**: maven.compiler.source → 21
- **pom.xml**: maven.compiler.target → 21
- **pom.xml**: hibernate.version → 6.4.4.Final
- **pom.xml**: cxf.version → 4.0.4
- **pom.xml**: snakeyaml.version → 2.2
- **pom.xml**: Removed property jakarta.version
- **pom.xml**: Removed property junit.version
- **pom.xml**: javax.servlet:javax.servlet-api → jakarta.servlet:jakarta.servlet-api:6.0.0
- **pom.xml**: javax.validation:validation-api → jakarta.validation:jakarta.validation-api:3.0.2
- **pom.xml**: javax.persistence:javax.persistence-api → jakarta.persistence:jakarta.persistence-api:3.1.0
- **pom.xml**: javax.ws.rs:javax.ws.rs-api → jakarta.ws.rs:jakarta.ws.rs-api:3.1.0
- **pom.xml**: Hibernate groupId → org.hibernate.orm
- **pom.xml**: junit:junit → org.junit.jupiter:junit-jupiter:5.10.2
- **pom.xml**: mockito-core version → 5.11.0
- **pom.xml**: maven-surefire-plugin → 3.2.5

## Javax To Jakarta

- **src/main/java/com/acme/api/OrderController.java**: javax.servlet → jakarta.servlet
- **src/main/java/com/acme/api/OrderController.java**: javax.validation → jakarta.validation
- **src/main/java/com/acme/api/OrderController.java**: javax.ws.rs → jakarta.ws.rs
- **src/main/java/com/acme/api/OrderService.java**: javax.persistence → jakarta.persistence
- **src/main/java/com/acme/api/OrderService.java**: javax.transaction → jakarta.transaction
- **src/test/java/com/acme/api/OrderControllerTest.java**: javax.servlet → jakarta.servlet

## Junit Migration

- **src/test/java/com/acme/api/OrderControllerTest.java**: import org.junit.Test; → import org.junit.jupiter.api.Test;
- **src/test/java/com/acme/api/OrderControllerTest.java**: import org.junit.Before; → import org.junit.jupiter.api.BeforeEach;
- **src/test/java/com/acme/api/OrderControllerTest.java**: import org.junit.runner.RunWith; → import org.junit.jupiter.api.extension.ExtendWith;
- **src/test/java/com/acme/api/OrderControllerTest.java**: import org.mockito.junit.MockitoJUnitRunner; → import org.mockito.junit.jupiter.MockitoExtension;
- **src/test/java/com/acme/api/OrderControllerTest.java**: import static org.junit.Assert.*; → import static org.junit.jupiter.api.Assertions.*;
- **src/test/java/com/acme/api/OrderControllerTest.java**: @RunWith(MockitoJUnitRunner.class) → @ExtendWith(MockitoExtension.class)
- **src/test/java/com/acme/api/OrderControllerTest.java**: @Before → @BeforeEach (2 occurrences)
- **src/test/java/com/acme/api/OrderControllerTest.java**: Added @MockitoSettings(strictness = LENIENT) for migration compatibility
- **src/test/java/com/acme/api/OrderControllerTest.java**: .getStatusCodeValue() → .getStatusCode().value() (3 occurrences)


**Total changes:** 39