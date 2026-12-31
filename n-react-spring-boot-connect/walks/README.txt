React and Spring Boot in one project: a list of city walks
https://techiworks.com/connect-react-to-spring-boot/

You need: Java 25 (JDK), Maven, and Node.js 26. You need no database.

While you develop, open two terminals:
  1. in this folder:       mvn spring-boot:run
  2. in the folder web:    npm install
                           npm run dev
Open http://localhost:5173. You see two walks. They come from Spring Boot (port 8080).

One jar with both, in this folder:
  mvn clean package
  java -jar target/walks.jar
Stop the first server before that, both use port 8080.
Open http://localhost:8080. You see the same list, now without Vite.
