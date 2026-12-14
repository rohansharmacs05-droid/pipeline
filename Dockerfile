
# Stage 1: Build application using Maven
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

# Copy Maven configuration
COPY pom.xml .

# Copy source code
COPY src ./src

# Build the application
RUN mvn clean package -DskipTests

# Stage 2: Run application
FROM eclipse-temurin:17-jre

WORKDIR /app

# Copy compiled application classes
COPY --from=build /app/target/classes ./classes

# Copy application dependencies
COPY --from=build /app/target/dependency ./dependency

# Run Java application
CMD ["java", "-cp", "classes:dependency/*", "vvce.calculator.App"]
