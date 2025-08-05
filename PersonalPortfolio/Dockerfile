# Stage 1: Build the app
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY . /app
RUN mvn clean package -DskipTests

# Stage 2: Run the app
FROM eclipse-temurin21-jdk
                    WORKDIR /app
                    COPY --from=build /app/target/PersonalPortfolio-0.0.1-SNAPSHOT.jar /app/app.jar

                    EXPOSE 8080

                    ENTRYPOINT ["java", "-jar", "/app/app.jar"]:
