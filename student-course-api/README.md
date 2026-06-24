# Student Course API

Spring Boot REST API for managing students, courses, and registrations.

## Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Docker
- Docker Compose
- GitHub Actions
- JUnit 5

## Features

- Create Student
- Create Course
- Register Student to Course
- Get Students
- Get Courses
- Get Registrations

## Run Locally

mvn spring-boot:run

## Run with Docker

docker compose up -d

## CI/CD

GitHub Actions automatically:

- Builds application
- Runs tests
- Builds Docker image
- Pushes image to Docker Hub