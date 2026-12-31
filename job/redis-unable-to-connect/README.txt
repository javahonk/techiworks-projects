Unable to connect to Redis: the old and the new property name

You need: JDK 25 and Maven 3.9, and Docker. Start Redis first, it listens on port 6390: docker compose up -d

Both folders hold the same program. Only src/main/resources/application.properties differs.

Build both, then run the one with the problem and the one with the repair:
    mvn -q -f before package
    mvn -q -f after package
    java -jar before/target/shop.jar
    java -jar after/target/shop.jar

When you have finished: docker compose down
