# Spring Boot Test Service (Maven)

Simple Spring Boot REST service with:
- `/api/hello` endpoint
- Unit test using MockMvc
- Dockerfile (multi-stage) to build and run the app

How to build locally:
```
mvn -DskipTests package
java -jar target/spring-boot-test-service-0.0.1-SNAPSHOT.jar
```

Run tests:
```
mvn test
```

Docker:
```
docker build -t spring-boot-test-service .
docker run -p 8080:8080 spring-boot-test-service
```

