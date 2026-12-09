# Etapa 1: Compilação do projeto
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

COPY pom.xml .

COPY src ./src

RUN mvn clean package -DskipTests

# Etapa 2: Servidor Payara
FROM payara/server-full:6

# Diretório de implantação
COPY --from=build /app/target/*.war /opt/payara/deployments/ROOT.war

# Porta da aplicação
EXPOSE 8080

ENV PORT=8080
