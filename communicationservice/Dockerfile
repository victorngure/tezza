FROM eclipse-temurin:21-jdk

WORKDIR /app

# Copy the JAR file
COPY target/app.jar app.jar

EXPOSE 8002

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]