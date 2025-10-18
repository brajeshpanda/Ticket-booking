FROM openjdk:21

COPY target/flight-app.jar  /usr/app/

WORKDIR /usr/app/

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "flight-app.jar"]