# React and Spring Boot in one project

A React page that loads a list from a Spring Boot API. While you develop, the Vite proxy passes the calls on; for production, Maven packs both into one jar.

The page with every step explained: [Connect React to Spring Boot: Vite Proxy and One Jar for Production](https://techiworks.com/connect-react-to-spring-boot/)

## Versions

| Software | Version |
| --- | --- |
| Java | 25 |
| Spring Boot | 4.2.1 |
| `react` | 19.3.1 |
| `react-dom` | 19.3.1 |
| `@vitejs/plugin-react` | 6.4.0 |
| `vite` | 8.4.6 |

## How to start it

You need: Java 25 (JDK), Maven, and Node.js 26. You need no database.

While you develop, open two terminals:

```text
1. in this folder:       mvn spring-boot:run
2. in the folder web:    npm install
                         npm run dev
```

Open `http://localhost:5173`. You see two walks. They come from Spring Boot (port 8080).

One jar with both, in this folder:

```text
mvn clean package
java -jar target/walks.jar
```

Stop the first server before that, both use port 8080.
Open `http://localhost:8080`. You see the same list, now without Vite.
