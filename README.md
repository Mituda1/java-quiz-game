# Java Software Application Quiz Game (Standalone Desktop)

A standalone window desktop software application built in Java with a structured Maven folder layout.

## Structured Folder Layout
```text
java-quiz-software-app/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── quizapp/
│   │   │           └── desktop/
│   │   │               ├── MainApp.java           # Desktop Entry Point (Swing/AWT)
│   │   │               ├── ui/
│   │   │               │   └── QuizMainWindow.java# Standalone JFrame Window & MenuBar
│   │   │               ├── engine/
│   │   │               │   └── QuizEngine.java    # Game State & Scoring Logic
│   │   │               ├── model/
│   │   │               │   └── Question.java      # Domain Question Entity
│   │   │               └── repository/
│   │   │                   └── QuestionBank.java  # Repository of Java Questions
│   │   └── resources/
│   │       └── application.properties             # Desktop Config
│   └── test/
│       └── java/
```

## How to Run Natively on your Machine:
1. Ensure Java 17+ and Maven are installed.
2. Build executable JAR:
   ```bash
   mvn clean package
   ```
3. Run the standalone window desktop application:
   ```bash
   java -jar target/java-quiz-software-app-1.0.0.jar
   ```
