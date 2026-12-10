
# Stage 1: Build
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# Stage 2: GlassFish
FROM eclipse-temurin:21-jdk

RUN apt-get update && apt-get install -y wget unzip \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /opt

RUN wget https://github.com/eclipse-ee4j/glassfish/releases/download/7.1.1/glassfish-7.1.1.zip \
    && unzip glassfish-7.1.1.zip \
    && rm glassfish-7.1.1.zip

ENV GLASSFISH_HOME=/opt/glassfish7/glassfish

# Deploy da aplicação
COPY --from=build /app/target/*.war \
    /opt/glassfish7/glassfish/domains/domain1/autodeploy/biblioteca.war

# Porta do Render
EXPOSE 10000

# Configuração e inicialização

# Render port configuration
EXPOSE 10000

CMD ["sh", "-c", "\
PORT=${PORT:-10000}; \
DOMAIN_XML=$GLASSFISH_HOME/domains/domain1/config/domain.xml; \
sed -i '/name=\"HTTP_LISTENER_PORT\"/s/value=\"[^\"]*\"/value=\"'\"$PORT\"'\"/' \"$DOMAIN_XML\"; \
echo '=== HTTP LISTENER CONFIGURATION ==='; \
grep 'HTTP_LISTENER_PORT' \"$DOMAIN_XML\"; \
exec $GLASSFISH_HOME/bin/asadmin start-domain --verbose domain1"]
