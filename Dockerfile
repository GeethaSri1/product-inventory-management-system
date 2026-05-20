# Use OpenJDK base image
FROM eclipse-temurin:21-jdk

# Set working directory
WORKDIR /app

# Copy jar file (change your jar name)
COPY target/*.jar app.jar

# Expose port
EXPOSE 8080

# Run jar
ENTRYPOINT ["java", "-jar", "app.jar"]
