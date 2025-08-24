FROM eclipse-temurin:21-jdk
WORKDIR /app

# Optional: run as non-root user
RUN addgroup --system appgroup && adduser --system appuser && chown -R appuser:appgroup /app
USER appuser

COPY target/*.jar app.jar

# Expose port (match server.port)
EXPOSE 8081

# Set a reasonable memory-friendly default and keep logs in console
ENTRYPOINT ["java","-XX:+UseContainerSupport","-Xms256m","-Xmx512m","-jar","/app/app.jar"]
