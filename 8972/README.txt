FIX client and server with QuickFIX/J

Needed: Java 21 or newer, Maven.

1. Open a terminal in this folder and start the server:
   mvn compile exec:java -Dexec.mainClass=OrderServer
   Wait for the line "server is ready".
2. Open a second terminal in the same folder and start the client:
   mvn exec:java -Dexec.mainClass=OrderClient
3. The server prints the order, the client prints the answer:
   order A-1001: 100.0 ACME at 59.99
   answer for A-1001: status 0, broker number B-1
4. Stop the server with Ctrl+C.

Port 9878 on this computer only. The counters of the messages are kept in the folder "store".
