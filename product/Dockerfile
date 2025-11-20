# Use an official OpenJDK 17 image as the base image
FROM openjdk:17-jdk-slim

# Set the working directory inside the container
WORKDIR /app

# Copy the Spring Boot JAR file into the container
# Replace with the actual location of your JAR file
COPY target/product-0.0.1-SNAPSHOT.jar /app/product-0.0.1-SNAPSHOT.jar

# Set the entry point to run the Spring Boot JAR file
ENTRYPOINT ["java", "-jar", "/app/product-0.0.1-SNAPSHOT.jar"]

# Expose the port your Spring Boot app is running on (default is 8080)
EXPOSE 8080
