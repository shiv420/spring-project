# ---------- Stage 1: Build ----------
FROM eclipse-temurin:21-jdk-alpine AS builder

WORKDIR /app
COPY . .

# Use maven wrapper if exists, else mvn
RUN ./mvnw -B -DskipTests clean package || mvn -B -DskipTests clean package

# ---------- Stage 2: Runtime Image ----------
FROM eclipse-temurin:21-jre-alpine

# Create non-root user (security best practice)
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

WORKDIR /app

# Copy only the fat JAR
COPY --from=builder /app/target/accounts-service-app.jar accounts-service-app.jar

# JVM performance & memory flags (adjust as needed)
ENV JAVA_OPTS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0"

EXPOSE 9062

ENTRYPOINT ["sh", "-c", "java --enable-preview $JAVA_OPTS -jar accounts-service-app.jar"]
