FROM maven:3.10-amazoncorretto-25 AS builder
WORKDIR /build

# Копируем только pom.xml для кэширования зависимостей
COPY pom.xml .

# Скачиваем все зависимости (слой кэшируется)
RUN mvn dependency:go-offline -B

RUN yum install -y git

RUN git clone https://github.com/rolyayu/avro-schema.git

# Копируем исходники и собираем
COPY src ./src
RUN mvn clean package -P docker -DskipTests

## Финальный этап
FROM ubuntu/jre:25-26.04_stable as runner

# Создаём непривилегированного пользователя
WORKDIR /app

# Копируем только собранный JAR из этапа сборки
COPY --from=builder /build/target/order-service.jar order-service.jar

EXPOSE 8081
ENTRYPOINT ["java", "-jar", "order-service.jar"]