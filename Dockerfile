# Construir la aplicación
FROM eclipse-temurin:25-jdk AS builder

# Directorio de trabajo
WORKDIR /app

# Copiar el código de la aplicación
COPY . .

# Construir la aplicación (uso de maven)
RUN chmod +x mvnw && ./mvnw clean package -DskipTests

# Correr la aplicación
FROM eclipse-temurin:25-jre

# Directorio de trabajo
WORKDIR /app

# Copiar el fichero JAR del builder
COPY --from=builder /app/reservofi-core/target/*.jar app.jar

# Exponer el puerto
EXPOSE 3000

# Comandos para lanzar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]