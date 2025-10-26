# Kafka Microservices (producer + consumer)

## What this repo contains
- producer-service: Spring Boot app (REST -> Kafka)
- consumer-service: Spring Boot app (Kafka -> H2 DB)
- docker-compose.yml to run Zookeeper, Kafka, producer, and consumer

## Run using Docker Compose
1. From repo root:
   docker-compose up --build

Services:
- Producer API: http://localhost:8081/api/messages (POST plain text)
- Consumer API: http://localhost:8082/api/messages (GET list)

Kafka broker: localhost:9092

H2: in-memory for consumer (console not exposed). For persistent DB, replace with MySQL/Postgres and update datasource in application-docker.yml.
