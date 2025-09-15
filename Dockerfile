# Стадия сборки
FROM eclipse-temurin:21-jdk-alpine as builder
WORKDIR /app
COPY . .
RUN ./gradlew build -x test --no-daemon

# Стадия запуска
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Копируем jar из стадии сборки
COPY --from=builder /app/build/libs/*.jar app.jar

# Expose оба возможных порта
EXPOSE 8080 8081

ENTRYPOINT ["java", "-jar", "-Dspring.profiles.active=${SPRING_PROFILES_ACTIVE:-prod}", "app.jar"]