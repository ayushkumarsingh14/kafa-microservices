FROM eclipse-temurin:17-jdk-jammy
ARG JAR_FILE=target/consumer-service-0.0.1-SNAPSHOT.jar
WORKDIR /app
COPY ${JAR_FILE} app.jar
EXPOSE 8080
ENTRYPOINT ["sh", "-c", "java -jar /app/app.jar"]
