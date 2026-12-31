Cannot call sendError() after the response has been committed

You need: JDK 25 and Maven 3.9

Both folders hold the same program. Only src/main/java/com/example/shop/TokenFilter.java differs.

Build both, then run the one with the problem and the one with the repair:
    mvn -q -f before package
    mvn -q -f after package
    java -jar before/target/shop.jar
    java -jar after/target/shop.jar
