# Etapa 1: compila a aplicação e gera o demo.war
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B clean package

# Etapa 2: Tomcat com a aplicação implantada
FROM tomcat:10.1-jdk17
COPY --from=build /app/target/demo.war /usr/local/tomcat/webapps/demo.war