A JAR with Ant and one library

Needed: Java (JDK) 25 and Apache Ant 1.10.
Load gson-2.15.0.jar from
https://repo1.maven.org/maven2/com/google/code/gson/gson/2.15.0/
and put it into the folder lib.
Build:  ant clean jar
Start:  java -jar build/tea.jar
You see: {"mint":3}
