CommitFailedException: ten slow jobs in one portion, or three at a time

You need: JDK 25 and Maven 3.9, and Docker. Start Kafka first, and wait ten seconds: docker compose up -d

Both folders hold the same program. Only src/main/java/com/example/shop/ShopApplication.java differs.

Build both, then run the one with the problem and the one with the repair:
    mvn -q -f before package
    mvn -q -f after package
    java -jar before/target/shop.jar
    java -jar after/target/shop.jar

When you have finished: docker compose down
