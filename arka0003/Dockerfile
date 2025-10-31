FROM gradle:8.6-jdk21-alpine AS builder

#Metadata
LABEL maintainer="mdxalexander"
LABEL authors="mdxalexander"

# Environment variables
ENV SPRING_PROFILES_ACTIVE=dev
ENV SERVER_PORT=8080

#compilation stage
WORKDIR /app-build

# Copy files required for build
COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .

#copy source code
COPY src src

#Permitions to execute gradlew
RUN chmod +x ./gradlew

#Build the application
RUN ./gradlew clean bootJar -x test --no-daemon

# Execution stage
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
COPY --from=builder /app-build/build/libs/*.jar /app/app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]