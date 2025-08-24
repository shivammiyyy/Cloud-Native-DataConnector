FROM eclipse-temurin:21-jdk
WORKDIR /app

# optional: create non-root user step (runs as root to create user, then switch)
RUN addgroup --system appgroup && adduser --system --ingroup appgroup appuser \
 && chown -R appuser:appgroup /app
USER appuser

COPY target/*.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java","-XX:+UseContainerSupport","-Xms256m","-Xmx512m","-jar","/app/app.jar"]
