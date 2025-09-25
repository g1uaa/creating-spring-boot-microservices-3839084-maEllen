

Steps:
1. Open IJ to existing project
2.
3. Cmds run

    a. for starting the explorecali-jpa app only in docker container (using H2 in-memory db and NO mySQL:
        first build the project as: mvn clean [compile|install]
        mvn jib:dockerBuild

        It’ll take our app and turn into an image (explorcali-jpa). It is bringing up the images (from docker hub) that are
         downloaded  (jre, lite linuxOS etc.). we can check our built image as:
        	$ docker images – can see our explorecaliJpa image

        To run the above image as container: do
            $ docker run -p 8080:8080 explorecali-jpa:3.0.0

        Access app as:    “localhost:8080/swagger-ui/inde.html” as:
        Now stop our app as below:
        $ docker ps -a
        $ docker stop <container id>  -- see screen below:
        $ docker rm <containerId>   -- removes container
        $ docker rmi <imageId>	 -- removes the image (jre, MySQL, explorecali etc.)


    b) for starting the explorecali-jpa app + docker compose to install the mySQL image (using MySQL db):
        mvn install spring-boot:run



5.  Use the Spring-cloud API Gwy
       a. useful links:
            https://docs.spring.io/spring-cloud-gateway/docs/4.0.9/reference/html/#shortcut-configuration
            create the project using spring-initializer, copy the jib-maven-plugin from 'explorecali-jpaa' project

          cmd to launch spring-gwy:
            mvn clean compile   //need to compile first before run jib:dockerBuild
            mvn jib:dockerBuild
            docker run -p8080:8080 <imageId>

          She is going to first connect the gwy app to ‘explorecali-jpa’ app first. Both the apps cannot use same
           port 8080 (she is using this for spring API gwy app), so she’ll launch the explorecali-jpa microservice
            on port 8082 instead (below) as:
          $ SERVER_PORT=8082 mvn install -DskipTests spring-boot:run
            access the tours service w/o gwy as: $ curl http://localhost:8082/tours
          note: above didn't work, but this works on my Lenovo laptop:
            mvn install -DskipTests spring-boot:run -Dspring-boot.run.arguments=--server.port=8082 &
            on git-bash check port as: netstat -a -o -n | grep 8082

       b.  configure the route(s) to your micorservice(s) in application.yaml file w/ predicates
           start spring-cloud gwy and now access the services via gwy (running at port 8080) as:
           $ curl http://localhost:8080/tours or $ curl http://localhost:8080/packages
           mine working curls:
                $ curl http://localhost:8082/tours OR $ curl http://localhost:8082/tourPackages

           Note: When you’ve Gateway running in Docker, backend (explorecali-jpaa) microservice on host
                 -	The route specified in gwy .yaml file  localhost in container != host machine
                 -	Use http://host.docker.internal:<port> instead



6.    Build and Deploy all 3 microservices with one command

        The cmd to run is:
            mvn <build and compile? <build docker image with jib> <create and orchestrate containers> OR
            mvn clean compile  jib:dockerBuild && docker-compose up

        once all the 5 containers|services are up - to test do:
            $ curl -v localhost:8080/packages

7.      Clean-up
            i. start with removing containers, images and then
            ii. Control + C is the command that stops the Docker containers running in the foreground.

            iii. remove volumes - that containers use for data storage:
               $ docker volume prune

            iv. there is data folder - used by MongoDB & MySQL to store data between runs, delete as
                $ rm -r data OR
                $ sudo su root //if above fails due to permission denied, Switch to the root user using
                    'sudo su root', will give you the necessary permissions to remove the folder
                $ rm -r data


8.          Additional
              - can check logs of running container as:
                ##### check logs or inspect image as
                ``
                docker logs <containername or containerId>
                \n
                docker inspect <containername>
                ``

                ##### enter Docker container
                ``
                docker exec -t -i <container_name|container_id> /bin/bash
                ``