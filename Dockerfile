FROM openjdk:21-ea-1-slim
ENV JAR_FILE hexagonalarchitecture-0.0.1-SNAPSHOT.jar
ENV JAR_HOME /usr/apps
COPY target/$JAR_FILE $JAR_HOME/
WORKDIR $JAR_HOME
ENTRYPOINT ["sh", "-c"]
# Health check Docker natif
HEALTHCHECK --interval=30s --timeout=3s --start-period=60s --retries=3 \
CMD [ "exec java -jar $JAR_FILE"]  CMD wget -qO- http://localhost:8080/actuator/health/liveness || exit 1
EXPOSE 8080


