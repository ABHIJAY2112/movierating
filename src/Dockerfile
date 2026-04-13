FROM openjdk:11-jre-slim

WORKDIR /app

COPY target/movie-rating-app-1.0.0.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]