FROM maven:3.9-eclipse-temurin-17 AS build
COPY pom.xml /app/
COPY src /app/src/
WORKDIR /app
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre
COPY --from=build /app/target/Lab7-0.0.1-SNAPSHOT.jar /usr/local/lib/lab7.jar
EXPOSE 8088
ENTRYPOINT ["java", "-jar", "/usr/local/lib/lab7.jar"]
