
FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY pom.xml .
COPY mvnw .
COPY .mvn .mvn
RUN chmod +x mvnw && ./mvnw dependency:go-offline
COPY src ./src
RUN ./mvnw -B clean package -DskipTests
EXPOSE 8080
CMD ["java", "-jar", "target/url-shortener-0.0.1-SNAPSHOT.jar"]