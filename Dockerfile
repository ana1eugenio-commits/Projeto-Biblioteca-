
# Etapa 1: Compilar o projeto
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# Etapa 2: GlassFish
FROM ghcr.io/eclipse-ee4j/glassfish:7.1.0

COPY --from=build /app/target/*.war /deploy/biblioteca.war

EXPOSE 8080
