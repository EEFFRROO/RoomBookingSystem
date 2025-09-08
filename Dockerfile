
# === Этап 1: Сборка приложения ===

FROM maven:3.9.11-eclipse-temurin-17-alpine AS builder

WORKDIR /build

# Копируем файлы для зависимостей

COPY pom.xml . 
RUN mvn dependency:go-offline -B

# Копируем исходный код

COPY src src

# Собираем приложение

RUN mvn package -DskipTests

# === Этап 2: Финальный образ ===

FROM eclipse-temurin:17-jre-alpine

# Устанавливаем временную зону

RUN apk add --no-cache tzdata && cp /usr/share/zoneinfo/Europe/Moscow /etc/localtime

# Создаем non-root пользователя

RUN addgroup -S spring && adduser -S spring -G spring

WORKDIR /app

# Копируем JAR из этапа сборки

COPY --from=builder --chown=spring:spring /build/target/*.jar app.jar

# Оптимизация JVM для контейнеров

ENV JAVA_OPTS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0 -XX:+AlwaysActAsServerClassMachine -Djava.security.egd=file:/dev/./urandom"

EXPOSE 8080

USER spring

ENTRYPOINT ["sh", "-c", "java ${JAVA_OPTS} -jar app.jar"]