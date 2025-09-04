# Java 30-Day Onboarding – Starter Repo

This repo contains runnable **day-by-day** Java exercises for a 30-day onboarding plan (JDK 21).
Each day is an independent Maven project — `cd` into a day and run:

```bash
mvn -q -DskipTests package
java -jar target/*-jar-with-dependencies.jar  # for non-Spring days
# or
mvn spring-boot:run  # on Spring Boot days
```

> Generated on 2025-09-04.
