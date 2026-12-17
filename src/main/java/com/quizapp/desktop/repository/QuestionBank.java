package com.quizapp.desktop.repository;

import com.quizapp.desktop.model.Question;
import java.util.List;

public class QuestionBank {
    public static List<Question> getStandardQuestions() {
        return List.of(
            new Question(
                "q1",
                "Maven Standard Directory Structure",
                "Where should production non-Java configuration files (like application.properties) be placed?",
                "my-project/\n├── src/\n│   ├── main/\n│   │   ├── java/\n│   │   └── resources/ <-- Config files here\n│   └── test/\n└── pom.xml",
                new String[]{ "src/main/resources/", "src/main/java/config/", "src/config/", "target/classes/" },
                0,
                "Maven dictates that resources must reside under src/main/resources to be packaged into the root of the JAR."
            ),
            new Question(
                "q2",
                "Package-Private Visibility",
                "Why is package-private visibility preferred for internal domain classes?",
                "package com.example.quiz.internal;\n\n// No public modifier\nclass InternalScoreCalculator {\n    int calculate() { return 100; }\n}",
                new String[]{
                    "It hides internal implementation details from external packages while allowing sibling classes to collaborate",
                    "It executes 2x faster than public methods",
                    "It is required by Spring Boot",
                    "It makes the class accessible to all subpackages"
                },
                0,
                "Package-private encapsulates implementation details within the package boundary, preventing architectural coupling."
            )
        );
    }
}