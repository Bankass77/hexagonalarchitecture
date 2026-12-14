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

**Ordre de déploiement**

# créer le namespace
kubectl apply -f k8s/namespace.yaml

# Créer les configurations
kubectl apply -f k8s/configmap.yaml
kubectl apply -f k8s/secret.yaml
kubectl apply -f k8s/database.yaml

# Déployer l'application
kubectl apply -f k8s/deployment.yaml
kubectl apply -f k8s/database-service.yaml
kubectl apply -f k8s/service.yaml

# Vérifier le déploiement
kubectl -n hexagonalarchitecture-app get pods -w

Vérifications

# Etats des pods
kubectl -n hexagonalarchitecture-app get pods

# Logs
kubectl  -n hexagonalarchitecture-app logs -l app=hexagonalarchitecture-app -f

# Décrire un pod(debuggings)
kubectl -n hexagonalarchitecture-app describe pod hexagonalarchitecture-app-xxxxx

# Test de connectivité interne
kubectl -n hexagonalarchitecture-app run curl --rm -it --image=curlimages/curl -- \
                curl http://hexagonalarchitecture-app/actuator/health

