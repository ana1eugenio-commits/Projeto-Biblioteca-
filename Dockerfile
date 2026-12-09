
# Etapa 1: Compilar o projeto
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# Etapa 2: Servidor GlassFish
FROM eclipse-temurin:21-jdk

# Instalar GlassFish
RUN apt-get update && apt-get install -y wget unzip

WORKDIR /opt

RUN wget https://github.com/eclipse-ee4j/glassfish/releases/download/7.1.1/glassfish-7.1.1.zip \
    && unzip glassfish-7.1.1.zip \
    && rm glassfish-7.1.1.zip

ENV GLASSFISH_HOME=/opt/glassfish7/glassfish

EXPOSE 8080

CMD ["/opt/glassfish7/glassfish/bin/asadmin", "start-domain", "--verbose", "domain1"]
