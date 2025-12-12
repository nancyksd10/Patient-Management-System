# ---------- BUILDER STAGE ----------
FROM eclipse-temurin:21-jdk AS builder

WORKDIR /app

# Copy gradle wrapper + build files
COPY gradlew .
COPY gradlew.bat .
COPY gradle ./gradle
COPY build.gradle .

RUN chmod +x gradlew

# Copy source code
COPY src ./src

# Build Spring Boot JAR
RUN ./gradlew clean generateProto bootJar --no-daemon



# ---------- RUNNER STAGE ----------
FROM eclipse-temurin:21-jre AS runner

WORKDIR /app

COPY --from=builder /app/build/libs/*.jar app.jar

EXPOSE 4001
EXPOSE 9001
ENTRYPOINT ["java", "-jar", "app.jar"]
