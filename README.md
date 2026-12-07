# Spring Boot Aufbau – Tag 8: Testing & Dokumentation

Begleitprojekt zum Kurstag auf java-developer.online:
<https://www.java-developer.online/tag-8-testing-dokumentation-spring/>

Ein User-Management mit Unit-, Repository-, Service-, Integrations- und Controller-Tests
und automatisch erzeugter API-Dokumentation (OpenAPI/Swagger).

## Voraussetzungen

- Java 17 oder neuer
- Maven 3.9+

## Schnellstart

```bash
# Alle Tests ausführen
mvn test

# Mit Coverage-Report
mvn test jacoco:report
# Report: target/site/jacoco/index.html

# App starten
mvn spring-boot:run

# Swagger UI öffnen
http://localhost:8080/swagger-ui.html
```

User anlegen, ohne Swagger:

```bash
curl -X POST localhost:8080/api/users -H 'Content-Type: application/json' \
     -d '{"username":"elyndra","email":"elyndra@example.com","password":"geheim"}'
curl localhost:8080/api/users/elyndra
curl localhost:8080/api/users/active
```

## Aufbau

```
src/main/java/com/example/
├── model/User.java                   Entity + Business-Logik (isValidEmail, isValidUsername, canLogin)
├── repository/UserRepository.java    Spring Data JPA
├── service/UserService.java          Validierung, Duplikat-Prüfung, Passwort-Hash (BCrypt)
├── controller/UserController.java    REST-API /api/users, mit OpenAPI-Annotationen
├── controller/GlobalExceptionHandler.java   400 bei ungültiger Eingabe, 409 bei Duplikaten
└── config/                           OpenApiConfig, PasswordConfig

src/test/java/com/example/
├── model/UserTest.java               Unit Tests (inkl. TDD-Beispiel aus Schritt 11)
├── repository/UserRepositoryTest.java   @DataJpaTest mit H2
├── service/UserServiceTest.java      Mockito
├── integration/UserIntegrationTest.java @SpringBootTest, Profil "test"
└── controller/UserControllerTest.java   @WebMvcTest + MockMvc
src/test/resources/application-test.properties
```

## Abweichungen vom Blogbeitrag

- **Spring Boot 3.3.4 und springdoc 2.6.0** statt springdoc 2.2.0 – die ältere Version passt nicht zu Spring Boot 3.3.
- **Nur `spring-security-crypto`** statt Spring Security komplett: wir brauchen nur den `PasswordEncoder`.
  Mit dem vollen Security-Starter wäre jede API erst einmal gesperrt (das ist Thema von Tag 4/5).
- **H2 im Scope `runtime`** statt `test`, damit `mvn spring-boot:run` ohne eigene Datenbank startet.
- **`GlobalExceptionHandler`** ergänzt, damit die in Swagger dokumentierten Codes 400 und 409 auch wirklich kommen.
- `User.isValidEmail()` ist schon im Endstand nach Schritt 11 (TDD, Pattern mit Subdomains).

Die Aufgaben für die 8 Stunden stehen in [AUFGABEN.md](AUFGABEN.md).
