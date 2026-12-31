Herbs: build a WAR with Ant

You need: a JDK (17 or newer), Apache Ant 1.10, Apache Tomcat 11.
Set CATALINA_HOME to the folder of Tomcat.

  ant           builds build/herbs.war
  ant deploy    builds it and copies it to Tomcat

Start Tomcat and open http://localhost:8080/herbs/ and http://localhost:8080/herbs/today
You see: Herb of the day: Thyme
