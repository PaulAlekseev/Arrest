# Первый этап: сборка приложения с конкретной версией Gradle
FROM gradle:8.7-jdk17 AS builder

WORKDIR /app

# Копируем только файлы сборки
COPY build.gradle.kts .
COPY settings.gradle.kts .
COPY gradle gradle
COPY src src

# Собираем приложение (используем gradle, а не gradlew)
RUN gradle clean bootJar -x test --no-daemon

# Второй этап: финальный образ
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Копируем собранный JAR
COPY --from=builder /app/build/libs/*.jar app.jar

# Создаём непривилегированного пользователя
RUN addgroup -S spring && adduser -S spring -G spring
USER spring

# Порт приложения
EXPOSE 8080

# Используем переменную окружения для настройки JVM
# При запуске можно переопределить: -e JAVA_OPTS="-Xmx512m -Xms256m"
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]