# Imagen oficial de Java 17
FROM eclipse-temurin:17-jdk

# Directorio de trabajo dentro del contenedor
WORKDIR /app

# JAR generado por Maven al contenedor
COPY target/BACKEND-SPRING-0.0.1-SNAPSHOT.jar app.jar

#  el puerto que usa Spring Boot
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
