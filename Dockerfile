# =========================
# BUILD STAGE
# =========================
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /app

# Copiamos primero el pom para cachear dependencias
COPY pom.xml .
RUN mvn -B -q dependency:resolve

# Ahora copiamos el código
COPY src ./src

# Compilamos
RUN mvn -B -q -DskipTests package

# =========================
# RUNTIME STAGE
# =========================
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENV SPRING_PROFILES_ACTIVE=production

ENTRYPOINT ["java","-jar","app.jar"]
