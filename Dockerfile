FROM maven:3.9.11-eclipse-temurin-17

WORKDIR /app

COPY pom.xml .
COPY src ./src

CMD ["mvn", "clean", "test"]
