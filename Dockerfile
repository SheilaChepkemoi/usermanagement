FROM eclipse-temurin:17-jre

WORKDIR /app

COPY target/usermanagement-0.0.1-SNAPSHOT.jar usermanagement-0.0.1-SNAPSHOT.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","usermanagement-0.0.1-SNAPSHOT.jar"]