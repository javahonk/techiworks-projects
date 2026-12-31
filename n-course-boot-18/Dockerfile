FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /build
COPY pom.xml .
RUN mvn -q -B dependency:go-offline
COPY src src
RUN mvn -q -B package -DskipTests \
 && java -Djarmode=tools -jar target/workshop-1.0.jar extract --layers --destination out

FROM eclipse-temurin:25-jre
WORKDIR /app
RUN useradd --system --no-create-home workshop
COPY --from=build /build/out/dependencies/ ./
COPY --from=build /build/out/spring-boot-loader/ ./
COPY --from=build /build/out/snapshot-dependencies/ ./
COPY --from=build /build/out/application/ ./
USER workshop
EXPOSE 8085
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "workshop-1.0.jar"]
