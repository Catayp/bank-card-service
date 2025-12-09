FROM amazoncorretto:21.0.9

LABEL maintainer="Bank Inc"

WORKDIR /app

COPY target/bank-card-service-1.0.0-SNAPSHOT.jar app.jar

ENV TZ=UTC
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "-Dspring.profiles.active=dev", "-Duser.timezone=UTC", "-Dfile.encoding=UTF-8", "app.jar"]
