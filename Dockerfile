FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app

# Copiamos el JAR que ya construiste con mvn clean package
COPY target/customer-microservice-0.0.1-SNAPSHOT.jar app.jar

# Ajusta si tu micro corre en otro puerto
EXPOSE 8091

ENV JAVA_OPTS=""
ENV SERVER_PORT=8091

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar --server.port=$SERVER_PORT"]

