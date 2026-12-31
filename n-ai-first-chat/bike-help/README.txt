Bike help: first call with Spring AI 2.1 and Spring Boot 4.2

You need: Java 21 or newer, Maven 3.9 or newer.
With a real model: an API key of OpenAI. Without a key: Node.js for the test server fake-ai.js.

A) Without a key
   1. In a first terminal:   node fake-ai.js
   2. In a second terminal, set two variables and start:
      Windows (cmd):   set OPENAI_API_KEY=test
                       set OPENAI_BASE_URL=http://127.0.0.1:18290/v1
      Linux, macOS:    export OPENAI_API_KEY=test
                       export OPENAI_BASE_URL=http://127.0.0.1:18290/v1
      Both:            mvn spring-boot:run

B) With a real key: set only OPENAI_API_KEY to your key, then mvn spring-boot:run

Test (one line):
   curl http://localhost:8080/ask -H "Content-Type: application/json" -d "{\"text\":\"My brake squeaks. What can I do?\"}"
You see with A: {"text":"This is a test answer."}
