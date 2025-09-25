
set M2_HOME=C:\tools_java\apache-maven-3.9.11
set PATH=%PATH%;%M2_HOME%\bin
mvn install -DskipTests spring-boot:run -Dspring-boot.run.arguments=--server.port=8082 &
  exit /b 0