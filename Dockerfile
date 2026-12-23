# ---- Stage 1: build the WAR with Maven ----
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /src
COPY pom.xml .
RUN mvn -q -B dependency:go-offline
COPY src ./src
RUN mvn -q -B clean package

# ---- Stage 2: run it on Tomcat ----
FROM tomcat:10.1-jre21
COPY --from=build /src/target/cloudvora.war /usr/local/tomcat/webapps/cloudvora.war
EXPOSE 8080
# open http://localhost:8080/cloudvora/
