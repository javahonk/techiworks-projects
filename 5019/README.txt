Shop: a Maven project with a parent and two modules

Needed: Java (JDK) 25 and Maven 3.9 or newer.
Build:  mvn package
Start on Windows:
  java -cp "shop-core/target/classes;shop-app/target/classes" com.example.shop.ShopApp
On Linux and macOS, write : in place of ;
You see: Price with tax: 11.90
