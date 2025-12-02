# Build stage
FROM gradle:7.6-jdk17 AS build
WORKDIR /app
COPY build.gradle settings.gradle ./
COPY gradle ./gradle
COPY src ./src
RUN gradle build -x test --no-daemon

# Runtime stage
FROM eclipse-temurin:17-jre
VOLUME /tmp
WORKDIR /app
COPY --from=build /app/build/libs/*.jar user-service.jar
EXPOSE 5001
ENTRYPOINT ["java", "-jar", "user-service.jar"]
