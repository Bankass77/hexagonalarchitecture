FROM openjdk:21-ea-1-slim
ENV JAR_FILE hexagonalarchitecture-0.0.1-SNAPSHOT.jar
ENV JAR_HOME /usr/apps
COPY target/$JAR_FILE $JAR_HOME/
WORKDIR $JAR_HOME
ENTRYPOINT ["sh", "-c"]
CMD [ "exec java -jar $JAR_FILE"]
EXPOSE 8080