FROM amazoncorretto:17-alpine
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} amount-service.jar
ENTRYPOINT ["java", "-jar","/amount-service.jar"]