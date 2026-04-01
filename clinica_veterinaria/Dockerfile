FROM eclipse-temurin:17-jdk
ARG JAR_FILE=target/clinica_veterinaria-0.0.1-SNAPSHOT.jar
COPY ${JAR_FILE} app_veterinaria.jar
ENTRYPOINT ["java","-jar","/app_veterinaria.jar"]