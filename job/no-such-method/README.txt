A method that does not exist: Micrometer with a version of its own

You need: JDK 25 and Maven 3.9

Both folders hold the same program. Only pom.xml differs.

Build both, then run the one with the problem and the one with the repair:
    mvn -q -f before package
    mvn -q -f after package
    java -jar before/target/shop.jar
    java -jar after/target/shop.jar
