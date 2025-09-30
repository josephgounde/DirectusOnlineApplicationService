FROM openjdk:21-slim

WORKDIR /app

# Copy the compiled Spring Boot application JAR file into the container
# The name of the JAR file will be in the format 'your-project-name-version.jar'
COPY target/DirectusFormExtend-0.0.1-SNAPSHOT.jar app.jar

# Expose the port your application listens on
# Spring Boot typically runs on port 8080 by default.
EXPOSE 8082

# The command to run the application when the container starts
ENTRYPOINT ["java", "-jar", "app.jar"]