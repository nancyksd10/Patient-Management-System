Patient service

1. create a spring initializer project,
 dependency spring web, postgress SQL driver, spring boot dev dools, validation, spring data JPA
2. Crate a java object and make it as an entity so it can persist in our database
3. Make database connection so we can see the objects create in our database as well
4. load h2database(in memory database) in build.gradle and now make the configuration in yaml or properties file.
We can use http://localhost:4000/h2-console, to fetch the database. Add values using data.sql to database.
5. make a get api call , to fetch all the patient data in postman or browser.
NOTE : gradle and spring boot version shoud be compatible. Accordingly the test dependency should also be used which is available in spring bott version.
ResponseEntity takes the DTO and coverts it to json.
6. whenever we write throw new Exception() , the flow stops and this exception is thrown
7. write a post api to create patient and save in database,write validation and improve error handling. Write validation for eistsByEmail(patient entity.)
8. Write a custom exception, and use a logger to print the exception message in logs.
9. 2 steps to handle exception, one is for client other is for us to debug.
10. update a patient, use put{id}
11. Validation control. Use validation group to validate different type of request in different type of api ike get, post,put
12. make delete api.
13. how to use openApi and swagger to generate documentation to describe what our API does

OPEN APT & SWAGGER ===============================================================================================
Open API and swagger is a tool and a standard for designing documentation and interacting with our APIs.
http://localhost:4000/v3/api-docs : use this url to see the documentation of you api. It can be in json or yaml.


DOCKER============================================================================================================
Since now we have created the service we want to make it production ready.
Docker simplify building and deployment of apps using lightweight container.
What docker does?
In enterprise environmenet microservices typically involves running a no of different apps software ad tools like multiple microservices, a database, a cache and a load balancer and we have to install all of these individually in our local machine where we are running the application. The version for each should be compatible too for a successful run. This is a headache to the developer. So this problem is solved by docker.Docker allows us to simplify this process by containerizing each of these individual things follow the config of the code and a nice packed up container
How docker works ?
We need some config, dependency, runtime(jdk) and code for our application to work.
Docker image is an artifact that contains all the source code and the runtime thats need for the app and any config and dependencies that we need for our app to work. And all these things gets packaged up inside this docker image. Docker image acts as a blueprint, used to create containers.
Once we have the docker image we can upload it to docker image repository or registry, this is where docker images are stored managed and distributed.And this is usually stored in the cloud and there are many providers who can store docker containers such as dockerHub ,AWS ECR, docker image repository(just like github), docker can also store images in local registry on your own development machine.
Once we have docker image in registry, we can pull the image and start the container.
14. How to create and start Docker Container?
We can either use intelliJ ultimate. And also CLI and docker desktop to view and manage your containers .
I am using intellij Community with docker plugin. So first we will create a patient-service-db docker image and run that.
After that we have to create a dockerFile, which has base image(runtime and build tools) and all the configuration to start the container.
Now create the docker image for the service.

1.)Make a docker container for patient-service-db (postgress)
2.)Make a docker container for patient-service.
3.) we can connect to database from intellij itself.
15. gRPC Architecture ============================================================================================

gRPC is an open source remote procedure call framework create by google in 2016. It was the rewrite of their internal RPC architecture.
A local procedure call is a function call within a process to execute some code.
A remote procedure call enables one machine to invoke some code on another machine as if its a local function call from a users perspective.gRPC is a popular implementation of RPC.
gRPC usues protocal buffers and protocol buffers is a very efficient binary encoding format much faster than json.
gRPC uses HTTP/2 streams.It allows multiple streams of messages over a single long lived TCP connection.This allows gRPC to handle many concurrent call over a TCP connections btw client and server.
Advantages : thriving developer ecosystem, it uses protocol buffers as its data interchange format.Protocol buffer is language agnostic and platform agnostic mechanism for Encoding structured data.
gRPC is build on top of HTTP/2 to provide a high-performance foundation at scale.
gRPC is the inner service communication mechanism of choice btw microservice in a data centers.

===============================================================================================================
Create a new micro service billing service
In pom.xml add the dependency form GitHub for graph and protobuf.
Now create protobuf file , proto file is used to describe the grpc service as well the request and response that our service is going to return
After creating the proto buf file, run maven command , billing service , lifecycle compile code. A target folder is returned after the compilation of billing service. Target -> generatedSources -> protobuf ->grpc java ->billing service -> BillingServiceGrpc.java
Now create a grpc Server , BillingGrpcService(gradle generateProto)
Now test the billing service . Fill the application.properties file . Configure port no for grpc server port and billing service port.
Run the grpc service
Now dockerize the billing service. create dockerFile and add configuration of that dockerFile ( start docker Desktop).Now the billing service runs on the container
Now we have created the grpc server and now we will add the client to send the request to grpc server. So let’s create the grpc client. When we create a grpc client in patient service
 , whenever a patient is created a billing account for the patient gets automatically created.
Add the same dependency in pom.xml of patient service. And also the build dependency.
Now we need to get the proto file. Copy the same proto file of billing in patient service. Name should be also billingServiceProto, since this file describes how to interact with  Billing service.
Now setup grpc client. patientService-> Src -> main -> grpc-> BillingServiceGrpcClient.java
BillingServiceGrpcClient.java  : BillingServiceBlockingStub - it is nested class  within a grpcBilling class that provides synchronous client calls to the grpc Server that is running in billing service.( same as restful class, it is using grpc request instead of rest request)
Now create the variable port no and logging.
Now initialize the client I.e. BillingServiceBlockingStub. Now create different method to use the grpc client. ( createBillingAccount)
Now we have to call the createBillingAccount method in our patient service which we created in grpc client. Call the createBillingAccount method in patientService. Add the environment variable in patientService (billing service address, billing service port). Now start billing service , patient service db , patient service. Hit create patient  request .
===============================================================================================================
gRPC and REST are synchronous : good for 1:1 micro service communication , But what about 1 to many micro service communication.
When we have many service to communicate where we do not want to wait, so we can use Kafka at that point.
For Asynchronous communication we can use kafka, so instead of waiting for the response a service can publish an event to a kafka topic and other service that need that information can consume it independently.
Kafka broker : Kafka broker is essentially a server that stores and delivers message to consumers.
Kafka topic : Inside kafka broker we have kafka topic and kafka topic is a categorized channel where messages are stored and exchanged. Events are stored in a specific format such as json or protobuf.
Event : event is a single piece of data that is stored in a topic and is sent from the producer.
Producer : producer is a some code that lives inside of our microservice that is used to send events or messages onto specific kafka topic and it contains any data that any of the consumers need in order to perform some business logic.
Consumer : Consumer are also some code that lives inside of individual microservice that is used to read any messages from a kafka topic.
gRPC : 1-1 microservice communication, when you need an immediate response (i.e. synchronous)
Kafka : 1-to-many microservice communication, when you do not need an immediate response(i.e. asynchronous)
==========================================================================================================
1. setup a kafka broker, we will do using docker.Get the image from dockerhub
2. create a docker image, host port (9092 default for kafka also add 9094). Then add environment variables.Run options
3.hit the run button , start the container.
4. now we want to connect to kafka broker
5. after connecting create a topic, then kafka producer and kafka consumer using intellij plugin.
6. Now add the kafka producer to patient service.
add the springFrameWork kafka dependency to build.gradle.Then create a kafka producer using KafkaTemplate.Then define the request the producer is going to send here we will use protobuff(but can use json or key value pair).
Create a patient proto file and compile. and generate all the request tha kafka producer is going to send to kafka topic.
Now create kafka producer, create the sendEvent method and use send method of kafka template.
Call the sendEvent method from patient service layer to patient service microservice layer.
Now add some configuration in patient service for kafka to work properly.
spring.kafka.producer.key-serializer= org.apache.kafka.common.serialization.StringSerialization
spring.kafka.producer.value-serializer= org.apache.kafka.common.serialization.ByteArraySerialization
add the port in patient-service , spring_kafka_bootstrap_server=kafka:9092

After this add the kafka consumer in the kafka template using plugin and subscribe to the patient , update the format for key to be string , value to be byteArray and start the consumer.When you hit createPatient you should be able to see the events.
Now make another microservice that consumes the message/events the kafka producer produces separately.
Create a new analytic microservice.Add dependency like spring web and spring apache kafka. After this add the protobuff dependency in build.gradle of analytics service.Add the proto file in analytics service
Now create the kafka consumer. @kafkaListener(topics="patient", groupId="analytics-service". Deserialize using parse.
Dockerize the analytics service.Run that and see if it starts.
