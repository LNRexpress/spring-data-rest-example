# spring-data-rest-example

A minimal Spring Boot application showcasing how Spring Data REST can be used
to quickly create a HATEOAS-enabled RESTful web service with search capabilities.

## Prerequisites

1. Java 21 or later
2. Apache Maven

## Build the App

```bash
mvn package
```

## Run the App

```bash
env SPRING_PROFILES_ACTIVE=local mvn spring-boot:run
```

## Interact with the App

### Create Users
```bash
curl -v -XPOST -H "Content-Type: application/json" -H "Accept: application/json" -d '{ "id": "abc12345", "firstName": "Chris", "lastName": "Doe" }' "http://localhost:8080/api/appUsers"
curl -v -XPOST -H "Content-Type: application/json" -H "Accept: application/json" -d '{ "id": "abc12346", "firstName": "Charles", "lastName": "Doe" }' "http://localhost:8080/api/appUsers"
```

### Get all Users (paginated)
```bash
curl -H "Accept: application/json" "http://localhost:8080/api/appUsers"
```

### Search for a User
```bash
curl -XPOST -H "Content-Type: application/json" -H "Accept: application/json" -d '{ "lastName": "doe" }' "http://localhost:8080/api/appUsers/search"
```

### Search for Users named "Chris"
```bash
curl -H "Accept: application/json" "http://localhost:8080/api/appUsers/namedChris"
```

### Search for Users named "Charles"
```bash
curl -H "Accept: application/json" "http://localhost:8080/api/appUsers/namedCharles"
```
