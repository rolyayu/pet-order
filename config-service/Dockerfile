FROM maven:3.10-amazoncorretto-25 AS builder
WORKDIR /build

# Копируем только pom.xml для кэширования зависимостей
COPY pom.xml .

# Скачиваем все зависимости (слой кэшируется)
RUN mvn dependency:go-offline -B

# Копируем исходники и собираем
COPY src ./src
RUN mvn clean package -DskipTests

## Финальный этап
FROM ubuntu/jre:25-26.04_stable as runner

# Создаём непривилегированного пользователя
WORKDIR /app

# Копируем только собранный JAR из этапа сборки
COPY --from=builder /build/target/config-service.jar config-service.jar

EXPOSE 8888
ENTRYPOINT ["java", "-jar", "config-service.jar"]