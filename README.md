# hexagonalarchitecture
**Using hexagonal architecture to build change-tolerable applications**

Following are the instructions to test the code samples.

You need to run these commands from within the application directory:

**To generate a JAR file**

`$ mvn clean package`
To create a note using the CLI adapter

$ `java -jar -Dspring.main.web-application-type=NONE target/hexagonalarchitecture-0.0.1-SNAPSHOT.jar createNote`

or with ./mvnw spring-boot:run -Dspring-boot.run.arguments=createNote

**To show notes using the CLI adapter**

$ `java -jar -Dspring.main.web-application-type=NONE target/hexagonalarchitecture-0.0.1-SNAPSHOT.jar printNotes`

or with ./mvnw spring-boot:run -Dspring-boot.run.arguments=printNotes


**To start the application using the REST adapter**

`$ java -jar target/hexagonalarchitecture-0.0.1-SNAPSHOT.jar`


**To create a note using the REST adapter**

`$ curl -X POST localhost:8080/api/v1/note -H 'Content-type:application/json' -d '{"title": "My goal for next week", "content": "I want to create a Java project to practice my Java skills"}'`


**To show notes using the REST adapter**

`$ curl http://localhost:8080/api/v1/note `
