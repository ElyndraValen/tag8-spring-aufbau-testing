# Tag 8 – Aufgaben (8 Stunden)

Arbeite die Blöcke der Reihe nach durch. Nach jedem Block: `mvn test` muss grün sein.

## Stunde 1 – Ankommen

- [ ] Projekt bauen: `mvn test`. Alle Tests grün?
- [ ] Coverage ansehen: `mvn test jacoco:report`, dann `target/site/jacoco/index.html` öffnen.
- [ ] App starten (`mvn spring-boot:run`), in Swagger UI einen User anlegen und wieder abrufen.

## Stunde 2 – Unit Tests (`UserTest`)

- [ ] Schreibe Tests für die Grenzfälle von `isValidUsername()`: genau 3 und genau 20 Zeichen (gültig), `null` (ungültig).
- [ ] Schreibe einen Test: aktiver User mit ungültiger E-Mail darf sich nicht einloggen (`canLogin()`).
- [ ] Bonus: Fasse die E-Mail-Tests mit `@ParameterizedTest` und `@ValueSource` zusammen.

## Stunde 3 – Repository Tests (`UserRepositoryTest`)

- [ ] Teste, dass zwei User mit gleichem Username nicht gespeichert werden können
      (Tipp: `assertThatThrownBy(() -> entityManager.persistAndFlush(...))`).
- [ ] Ergänze im Repository `List<User> findByActiveFalse()` und teste sie.

## Stunde 4 – Service Tests mit Mockito (`UserServiceTest`)

- [ ] Prüfe mit einem `ArgumentCaptor`, dass `save()` den **gehashten** Passwort-Wert bekommt.
- [ ] Teste `findActiveUsers()` mit einem Mock, der zwei User liefert.

## Stunde 5 – Integration Tests (`UserIntegrationTest`)

- [ ] Teste den Ablauf: User anlegen → deaktivieren → `findActiveUsers()` ist leer.
- [ ] Teste: doppelte E-Mail wird abgelehnt (`Email already exists`).
- [ ] Frage zum Nachdenken: Warum braucht dieser Test `@Transactional`, `UserServiceTest` aber nicht?

## Stunde 6 – Controller Tests (`UserControllerTest`)

- [ ] Neuer Endpoint `PATCH /api/users/{id}/deactivate` → ruft `userService.deactivateUser(id)`, Antwort `204`.
      **Erst den Test schreiben**, dann den Endpoint (TDD!).
- [ ] Teste, dass ein unbekannter User beim Deaktivieren `400` liefert.

## Stunde 7 – API-Dokumentation

- [ ] Dokumentiere den neuen Endpoint mit `@Operation` und `@ApiResponses`.
- [ ] Schau dir die Antwort von `POST /api/users` an: Das Passwort (als Hash) steht im JSON.
      Sorge dafür, dass es nie ausgeliefert wird (Tipp: `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)`),
      und schreibe zuerst einen Controller-Test, der das prüft.
- [ ] Öffne `http://localhost:8080/v3/api-docs` – das ist die rohe OpenAPI-Beschreibung.

## Stunde 8 – TDD-Übung und Abschluss

- [ ] Neue Regel per TDD: Ein Username darf nur Buchstaben, Ziffern und `_` enthalten.
      RED (Test) → GREEN (Code) → REFACTOR.
- [ ] Coverage-Report erneut erzeugen: Liegst du über 80 %? Welche Zeilen sind noch rot, und lohnt sich ein Test dafür?
- [ ] Commit mit einer sauberen Nachricht – morgen geht es mit Tag 9 (Actuator) weiter.
