# pdfChat
# Steps to follow :

#### Github Action: code -> new jar -> img -> container -> endpoint
img vs container
img- is a recipe to create container
container - is an running instance of the img. within container appln will run

1. code to create jar file written in docker file -> to build/create jar file run on cmd: `./mvnw clean package -DskipTests` U can see jar file in target folder.
2. To build img :`docker build -t structural-chunking-chatbot:v1 .` .
3. To run img : `docker run -d -p 8080:8080 structural-chunking-chatbot:v1`. \
   -d = deattach mode - mean u can use terminal for other purpose
   docker img will run on 8080 define on code, we can access to local machine use port mapping -p, 
   left-port=8080: local machine, right port=8080: docker img. so within container 8080, map that to local 8080.
4. To check running container img: `docker ps`
5. To stop docker: `docker stop img name / container id`

### Now we will push img to docker hub, so that we can fetch/use on Remote Server / ec2 .
#### Remote Server : img -> container -> Endpoint

6. To push img on docker hub we have to tag img first: `docker tag img name:version username/img name:version` -> 
 `docker tag structural-chunking-chatbot:v1 shadow5469/structural-chunking-chatbot:v1`
7. To push img on docker hub: `docker push username/img name:version` -> 
 `docker push shadow5469/structural-chunking-chatbot:v1`

Now U can use this img anywhere.
