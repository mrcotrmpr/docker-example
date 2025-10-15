# ---- Build stage ----
# Use the official Maven image with JDK 17 to build the project
FROM maven:3.9-eclipse-temurin-17 AS build

# Set working directory inside the container
WORKDIR /app

# Copy only the Maven descriptor first for dependency caching
COPY pom.xml .

# Copy application source code into the container
COPY src ./src

# Build the application (skip tests for faster builds)
RUN mvn -q -DskipTests package

# ---- Runtime stage ----
# Use a lightweight JRE image for running the app
FROM eclipse-temurin:17-jre-alpine

# Set working directory inside the container
WORKDIR /app

# Copy the compiled JAR from the build stage
# The wildcard allows flexibility with versioned artifact names
COPY --from=build /app/target/*-SNAPSHOT.jar /app/app.jar

# Expose the backend port (default for Spring Boot)
EXPOSE 8080

# Define the startup command for the container
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
