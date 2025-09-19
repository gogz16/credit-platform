
FROM maven:3.9.4-eclipse-temurin-17 AS build
WORKDIR /app
COPY . .
RUN mvn -q -DskipTests clean package


FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/credit-processor-*.jar app.jar
ENTRYPOINT ["java","-jar","/app/app.jar"]

