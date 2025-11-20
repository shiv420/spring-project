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
COPY --from=builder /app/target/config-server-app.jar config-server-app.jar

# JVM performance & memory flags (adjust as needed)
ENV JAVA_OPTS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0"

EXPOSE 8087

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar config-server-app.jar"]
