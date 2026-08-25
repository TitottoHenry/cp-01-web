FROM maven:3.9.8-eclipse-temurin-17-alpine AS build
WORKDIR /opt/app
COPY . .
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-alpine-3.23
WORKDIR /opt/app
COPY --from=build /opt/app/target/app.jar /opt/app/app.jar

# Porta padrão da aplicação Spring Boot
EXPOSE 8080

# Profile padrão do container. Pode ser sobrescrito em tempo de execução com:
#   docker run -e SPRING_PROFILES_ACTIVE=prd ...
# O Spring Boot lê a variável de ambiente SPRING_PROFILES_ACTIVE nativamente,
# não é necessário repassá-la manualmente via -D (isso não funciona
# corretamente em CMD/ENTRYPOINT no formato exec, pois não há shell
# interpretando a variável).
ENV SPRING_PROFILES_ACTIVE=default

ENTRYPOINT ["java", "-jar", "app.jar"]
