Tickets: Log4j 2 in a web application

You need: a JDK (17 or newer), Maven, Tomcat 11.

  mvn package
  copy target/tickets.war to the folder webapps of Tomcat, start Tomcat

Open http://localhost:8080/tickets/ticket?seats=2 and then ...?seats=two
Look at logs/tickets.log in the folder of Tomcat.
Another folder: set the environment variable TICKETS_LOG_DIR before the start.
